package com.ejb.services.impl;

import java.util.List;


import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.jpa.*;
import com.ejb.services.*;

@Stateless
public class ProvalaServiceImpl implements ProvalaService {
    @PersistenceContext(unitName = "ObezbedjenjeApplication")
    private EntityManager em;

    @Override
    public void addProvala(int ObjekatId, String vremeProvale, String opis) {
        Objekat obj = em.find(Objekat.class, ObjekatId);
        Provala provala = new Provala(obj, vremeProvale, opis);
        obj.setStatus(true); // Dodata provala
        em.persist(provala);
        em.merge(obj); // Ažuriraj objekat u bazi
    }

    @Override
    public void updateProvala(int ProvalaId, int ObjekatId, String vremeProvale, String opis) {
        Provala p = em.find(Provala.class, ProvalaId);
        Objekat obj = em.find(Objekat.class, ObjekatId);
        p.setDatumProvale(vremeProvale);
        p.setObjekat(obj);
        p.setOpis(opis);

        // Dodaj logiku za promenu statusa objekta u zavisnosti od opisa
        if (opis.equalsIgnoreCase("provaljeno")) {
            obj.setStatus(true); // Objekat ugrožen
        } else if (opis.equalsIgnoreCase("zavrsena")) {
            obj.setStatus(false); // Objekat više nije ugrožen
        }
        em.merge(p);
        em.merge(obj);
    }


    @Override
    public void removeProvala(int ProvalaId) {
        Provala p = em.find(Provala.class, ProvalaId);
        if (p != null) {
            Objekat obj = p.getObjekat();
            em.remove(p);
            obj.setStatus(false);
            em.merge(obj);
        }
    }

    @Override
    public List<Provala> sveProvale() {
        return em.createQuery("SELECT p FROM Provala p", Provala.class).getResultList();
    }



    @Override
    public List<Provala> sveProvalePoObjektu(int objId) {
        return em.createQuery("SELECT p FROM Provala p WHERE p.objekat.idObjekat = :objekatId", Provala.class)
                 .setParameter("objekatId", objId)
                 .getResultList();
    }

    @Override
    public Provala GetProvala(int Id) {
        return em.find(Provala.class, Id);
    }

    @Override
    public Provala GetProvalaImeObj(String ime) {
      
        List<Objekat> objekti = em.createQuery("SELECT o FROM Objekat o WHERE o.naziv = :ime", Objekat.class)
                                  .setParameter("ime", ime)
                                  .getResultList();
        if (!objekti.isEmpty()) {
            Objekat o = objekti.get(0);
            List<Provala> provale = em.createQuery("SELECT p FROM Provala p WHERE p.objekat = :objekat", Provala.class)
                                      .setParameter("objekat", o)
                                      .getResultList();
            return provale.isEmpty() ? null : provale.get(0);
        }
        return null;
    }
}
