package com.ejb.services.impl;

import java.util.List;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.jpa.*;



import com.ejb.services.*;

@Stateless
public class SnimakServiceImpl implements SnimakService {
	@PersistenceContext(unitName = "ObezbedjenjeApplication")
    private EntityManager em;
	public void addSnimak(int ObjId, String vremeProvale, String putanja, int idServera, int idMasina) {
	    Objekat o = em.find(Objekat.class, ObjId);
	    Masina m = em.find(Masina.class, idMasina);
	    Server s = em.find(Server.class, idServera);
	    Snimak snimak = new Snimak(ObjId, vremeProvale, putanja, o, false, s, m);
	    em.persist(snimak);
	}

	public void updateSnimak(int IdSnimka, int ObjekatId, String vremeProvale, String putanja, boolean poslato, int masinaId, int serverId) {
	    Snimak s = em.find(Snimak.class, IdSnimka);
	    if (s != null) {
	        s.setDatumSnimanja(vremeProvale);
	        s.setObjekatId(ObjekatId);

	        Objekat o = em.find(Objekat.class, ObjekatId);
	        s.setObjekat(o);

	        s.setPutanja(putanja);
	        s.setPoslato(poslato);

	       
	        Masina m = em.find(Masina.class, masinaId);
	        s.setMasina(m);

	        
	        Server server = em.find(Server.class, serverId);
	        s.setServer(server);

	        em.merge(s); // sačuvaj izmene
	    }
	}

	public void deleteSnimak(int IdSnimka) {
	    Snimak s = em.find(Snimak.class, IdSnimka);
	    em.remove(s);
	}

    public List<Snimak> listaSnimaka() {
        List<Snimak> sviSnimci = em.createQuery("SELECT s FROM Snimak s", Snimak.class).getResultList();
        return sviSnimci;
    }

    public Snimak GetSnimak(int Id) {
        Snimak s = em.find(Snimak.class, Id);
        return s;
    }

    public List<Snimak> listaSnimakaPoObjektu(int ObjId) {
        List<Snimak> snimci = em.createQuery("SELECT s FROM Snimak s WHERE s.ObjekatId = :objekatId", Snimak.class)
                .setParameter("objekatId", ObjId)
                .getResultList();
        return snimci;
    }

    public void posaljiSnimkeNaServer(List<Snimak> snimci) {
        for (Snimak snimak : snimci) {
            // Dohvatanje mašine povezane sa objektom snimka
            Masina masina = snimak.getObjekat().getMasina();
            if (masina == null) {
            	System.out.println(String.format("Nema mašine povezane sa objektom: %s", snimak.getObjekat().getNaziv()));
                continue; // Preskoči ako mašina nije postavljena
            }

            // Dohvatanje servera na koji je mašina povezana
            Server server = masina.getServer();
            if (server == null) {
            	System.out.print("Nema servera povezanog sa mašinom: ");
            	System.out.println(masina.getLokacija());

                continue; // Preskoči ako server nije postavljen
            }

            // Logika slanja snimka na server

            if (snimak.getObjekat().getStatus() == true) // PROVALA U TOKU
            {
                try {
                    boolean uspesno = posaljiNaServer(snimak, server);
                    if (uspesno) {
                        // Ažuriranje statusa snimka u bazi (pretpostavljam da postoji polje 'poslat')
                        snimak.setPoslato(true);
                        em.merge(snimak); // Ažuriranje u bazi
                        System.out.print("Snimak '");
                        System.out.print(snimak.getPutanja());
                        System.out.println("' je uspešno poslat na server.");

                    } else {
                        System.out.println("Greška prilikom slanja snimka");
                        System.out.println(snimak.getPutanja());
                    }

                } catch (Exception e) {
                    System.out.println("Došlo je do greške prilikom slanja snimka: ");
                    System.out.println(e.getMessage());
                }
            }

        }
    }

    public boolean posaljiNaServer(Snimak snimak, Server server) {

        System.out.println("Povezivanje sa serverom ");
        System.out.println( server.getAdresa());
        

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            return false;
        }
        System.out.print("Snimak '");
        System.out.print(snimak.getPutanja());
        System.out.print("' je poslat na server '");
        System.out.print(server.getNaziv());
        System.out.println("'.");

        server.getListaSnimaka().add(snimak);
        return true; // Simuliraj uspešno slanje
    }

    public boolean posaljiNaMasinu(Snimak snimak, Masina masina) {
    	System.out.print("Povezivanje sa masinom ");
    	System.out.print(masina.getLokacija());
    	System.out.println("...");


        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            return false;
        }
        System.out.print("Snimak '");
        System.out.print(snimak.getPutanja());
        System.out.print("' se cuva na masini '");
        System.out.print(masina.getLokacija());
        System.out.println("'.");

        masina.getSnimci().add(snimak);
        return true; // Simuliraj uspešno slanje

    }

    public void cuvajSnimkeNaMasini(List<Snimak> snimci) {
        for (Snimak snimak : snimci) {
            // Dohvatanje mašine povezane sa objektom snimka
            Masina masina = snimak.getObjekat().getMasina();
            if (masina == null) {
            	System.out.print("Nema mašine povezane sa objektom: ");
            	System.out.println(snimak.getObjekat().getNaziv());

                continue; // Preskoči ako mašina nije postavljena
            }
            try {
                boolean uspesno = posaljiNaMasinu(snimak, masina);
                if (uspesno) {
                    snimak.setPoslato(true);
                    em.merge(snimak);
                    System.out.print("Snimak '");
                    System.out.print(snimak.getPutanja());
                    System.out.println("' je uspešno sacuvan na masini.");

                } else {
                	System.out.print("Greška prilikom cuvanja snimka '");
                	System.out.print(snimak.getPutanja());
                	System.out.println("'.");

                }
            } catch (Exception e) {
            	System.out.print("Doslo je do greske prilikom slanja snimka: ");
            	System.out.println(e.getMessage());

            }
        }
    }

    @SuppressWarnings("null")
    @Override
    public List<Snimak> GetSnimakObjNaziv(String naziv) {
        Objekat o = em.find(Objekat.class, naziv);
        List<Snimak> snimci = em.createQuery("SELECT s FROM Snimak s", Snimak.class).getResultList();
        List<Snimak> slanje = new ArrayList<>();
        for (int i = 0; i < snimci.size(); i++) {
            if (snimci.get(i).getObjekat() == o)
                slanje.add(snimci.get(i));
        }
        return slanje;

    }

	
}
