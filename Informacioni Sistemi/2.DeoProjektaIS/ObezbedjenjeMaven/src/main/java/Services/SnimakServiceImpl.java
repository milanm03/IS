package Services;

import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;

import Entities.Masina;
import Entities.Objekat;
import Entities.Server;
import Entities.Snimak;

@Remote(ServerService.class)
@Stateless
public class SnimakServiceImpl implements SnimakService {
    private EntityManager em;

    public SnimakServiceImpl() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ObezbedjenjePU");
        this.em = emf.createEntityManager();
    }

    public void addSnimak(int ObjId, String vremeProvale, String putanja, int idServera, int idMasina) {
        Objekat o = em.find(Objekat.class, ObjId);
        Masina m = em.find(Masina.class, idMasina);
        Server s = em.find(Server.class, idServera);
        Snimak snimak = new Snimak(ObjId, vremeProvale, putanja, o, false, s, m);
        em.getTransaction().begin();
        em.persist(snimak);
        em.getTransaction().commit();
    }

    public void updateSnimak(int IdSnimka, int ObjekatId, String vremeProvale, String putanja, boolean poslato) {
        Snimak s = em.find(Snimak.class, IdSnimka);
        s.SetDatumSnimanja(vremeProvale);
        s.SetObjekatId(ObjekatId);
        Objekat o = em.find(Objekat.class, ObjekatId);
        s.SetObjekat(o);
        s.SetPutanjaDoSnimka(putanja);
        s.SetPoslato(poslato);
        em.getTransaction().begin();
        em.merge(s);  // Ispravljeno sa refresh na merge
        em.getTransaction().commit();
    }

    public void deleteSnimak(int IdSnimka) {
        Snimak s = em.find(Snimak.class, IdSnimka);
        if (s != null) {
            em.getTransaction().begin();
            em.remove(s);
            em.getTransaction().commit();
        }
    }

    public List<Snimak> listaSnimaka() {
        List<Snimak> sviSnimci = em.createQuery("SELECT s FROM Snimak s", Snimak.class).getResultList();
        return sviSnimci;
    }

    public Snimak GetSnimak(int Id) {
        return em.find(Snimak.class, Id);
    }

    public List<Snimak> listaSnimakaPoObjektu(int ObjId) {
        List<Snimak> snimci = em.createQuery("SELECT s FROM Snimak s WHERE s.objekat.idObjekta = :objekatId", Snimak.class)
                .setParameter("objekatId", ObjId)
                .getResultList();
        return snimci;
    }

    public void posaljiSnimkeNaServer(List<Snimak> snimci) {
        for (Snimak snimak : snimci) {
            Masina masina = snimak.getObjekat().getMasina();
            if (masina == null) {
                System.out.println("Nema mašine povezane sa objektom: " + snimak.getObjekat().getNaziv());
                continue;
            }
            Server server = masina.getServer();
            if (server == null) {
                System.out.println("Nema servera povezanog sa mašinom: " + masina.getLokacija());
                continue;
            }
            if (snimak.getObjekat().getStatusObjekta() == true) { // PROVALA U TOKU
                try {
                    boolean uspesno = posaljiNaServer(snimak, server);
                    if (uspesno) {
                        snimak.SetPoslato(true);
                        em.getTransaction().begin();
                        em.merge(snimak);
                        em.getTransaction().commit();
                        System.out.println("Snimak '" + snimak.GetPutanjaDoSnimka() + "' je uspešno poslat na server.");
                    } else {
                        System.out.println("Greška prilikom slanja snimka '" + snimak.GetPutanjaDoSnimka() + "'.");
                    }
                } catch (Exception e) {
                    System.out.println("Došlo je do greške prilikom slanja snimka: " + e.getMessage());
                }
            }
        }
    }

    public boolean posaljiNaServer(Snimak snimak, Server server) {
        System.out.println("Povezivanje sa serverom " + server.getAdresaServera() + "...");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            return false;
        }
        System.out.println("Snimak '" + snimak.GetPutanjaDoSnimka() + "' je poslat na server '" + server.getNaziv() + "'.");
        server.getSnimci().add(snimak);
        return true;
    }

    public boolean posaljiNaMasinu(Snimak snimak, Masina masina) {
        System.out.println("Povezivanje sa masinom " + masina.getLokacija() + "...");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            return false;
        }
        System.out.println("Snimak '" + snimak.GetPutanjaDoSnimka() + "' se cuva na masini '" + masina.getLokacija() + "'.");
        masina.getSnimci().add(snimak);
        return true;
    }

    public void cuvajSnimkeNaMasini(List<Snimak> snimci) {
        for (Snimak snimak : snimci) {
            Masina masina = snimak.getObjekat().getMasina();
            if (masina == null) {
                System.out.println("Nema mašine povezane sa objektom: " + snimak.getObjekat().getNaziv());
                continue;
            }
            try {
                boolean uspesno = posaljiNaMasinu(snimak, masina);
                if (uspesno) {
                    snimak.SetPoslato(true);
                    em.getTransaction().begin();
                    em.merge(snimak);
                    em.getTransaction().commit();
                    System.out.println("Snimak '" + snimak.GetPutanjaDoSnimka() + "' je uspešno sacuvan na masini.");
                } else {
                    System.out.println("Greška prilikom cuvanja snimka '" + snimak.GetPutanjaDoSnimka() + "'.");
                }
            } catch (Exception e) {
                System.out.println("Doslo je do greske prilikom slanja snimka: " + e.getMessage());
            }
        }
    }

    @Override
    public List<Snimak> GetSnimakObjNaziv(String naziv) {
        try {
            Objekat o = em.createQuery("SELECT o FROM Objekat o WHERE o.naziv = :naziv", Objekat.class)
                    .setParameter("naziv", naziv)
                    .getSingleResult();

            List<Snimak> snimci = em.createQuery("SELECT s FROM Snimak s WHERE s.objekat = :objekat", Snimak.class)
                    .setParameter("objekat", o)
                    .getResultList();

            return snimci;
        } catch (NoResultException e) {
            return java.util.Collections.emptyList();
        }
    }
}
