package Services;

import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;

import Entities.Objekat;
import Entities.Provala;

@Remote(ProvalaService.class)
@Stateless
public class ProvalaServiceImpl implements ProvalaService {

    private EntityManager em;

    // Ovo koristimo samo u testovima
    public void setEntityManager(EntityManager em) {
        this.em = em;
    }

    public void addProvala(int ObjekatId, String vremeProvale, String opis) {
        Objekat obj = em.find(Objekat.class, ObjekatId);
        Provala provala = new Provala(obj, vremeProvale, opis);
        obj.SetStatusObjekta(true); // Dodata provala

        em.getTransaction().begin();
        em.persist(provala);
        em.getTransaction().commit();
    }

    public void updateProvala(int ProvalaId, int ObjekatId, String vremeProvale, String opis) {
        Provala p = em.find(Provala.class, ProvalaId);
        Objekat obj = em.find(Objekat.class, ObjekatId);
        p.SetDatumProvale(vremeProvale);
        p.setObjekat(obj);
        p.SetOpisProvale(opis);

        em.getTransaction().begin();
        em.merge(p);
        em.getTransaction().commit();
    }

    public void removeProvala(int ProvalaId) {
        Provala p = em.find(Provala.class, ProvalaId);
        if (p != null) {
            Objekat obj = p.getObjekat();  // >>> pre brisanja!
            em.getTransaction().begin();
            em.remove(p);
            obj.SetStatusObjekta(false);
            em.getTransaction().commit();
        }
    }


    public List<Provala> sveProvale() {
        return em.createQuery("SELECT p FROM Provala p", Provala.class).getResultList();
    }

    public Provala provala(int Id) {
        return em.find(Provala.class, Id);
    }

    public List<Provala> sveProvalePoObjektu(int objId) {
        return em.createQuery("SELECT p FROM Provala p WHERE p.objekat.idObjekta = :objekatId", Provala.class)
                 .setParameter("objekatId", objId)
                 .getResultList();
    }

    @Override
    public Provala GetProvala(int Id) {
        return em.find(Provala.class, Id);
    }

    @Override
    public Provala GetProvalaImeObj(String ime) {
        try {
            Objekat o = em.createQuery("SELECT o FROM Objekat o WHERE o.naziv = :ime", Objekat.class)
                          .setParameter("ime", ime)
                          .getSingleResult();

            List<Provala> provale = em.createQuery("SELECT p FROM Provala p WHERE p.objekat = :objekat", Provala.class)
                                      .setParameter("objekat", o)
                                      .getResultList();

            if (!provale.isEmpty()) {
                return provale.get(0);
            }
        } catch (NoResultException e) {
            // Nema objekta sa tim imenom
        }

        return null;
    }
}
