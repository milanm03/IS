package com.ejb.services.impl;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.jpa.*;
import com.ejb.services.*;

@Stateless
public class MasinaServiceImpl implements MasinaService {

    @PersistenceContext(unitName = "ObezbedjenjeApplication")
    private EntityManager em;

    @Override
    public void addMasina(String lokacija, int Id_servera) {
        Server ser = em.find(Server.class, Id_servera);
        Masina mas = new Masina(lokacija, ser);
        em.persist(mas);
    }

    @Override
    public void updateMasina(int masinaId, String lokacija, int Id_servera) {
        Server ser = em.find(Server.class, Id_servera);
        Masina mas = em.find(Masina.class, masinaId);
        mas.setLokacija(lokacija);
        mas.setServer(ser);
    }

    @Override
    public void deleteMasina(int masinaId) {
        Masina mas = em.find(Masina.class, masinaId);
        if (mas != null) {
            em.remove(mas);
        }
    }

    @Override
    public List<Masina> listaMasina() {
        // Ovde koristimo LEFT JOIN FETCH kako bi lista odmah imala inicijalizovane snimke
        return em.createQuery(
            "SELECT DISTINCT m FROM Masina m LEFT JOIN FETCH m.snimci", Masina.class)
            .getResultList();
    }

    @Override
    public Masina getMasina(int id) {
        return em.createQuery(
            "SELECT m FROM Masina m LEFT JOIN FETCH m.snimci WHERE m.idmasina = :id", Masina.class)
            .setParameter("id", id)
            .getSingleResult();
    }

    @Override
    public Masina getMasinaLokacija(String lok) {
        List<Masina> masine = em.createQuery(
            "SELECT DISTINCT m FROM Masina m LEFT JOIN FETCH m.snimci WHERE m.lokacija = :lok", Masina.class)
            .setParameter("lok", lok)
            .getResultList();
        return masine.isEmpty() ? null : masine.get(0);
    }

    @Override
    public List<Snimak> getlistaSnimakaNaMasini(int id) {
        return em.createQuery(
            "SELECT s FROM Snimak s WHERE s.masina.idmasina = :id", Snimak.class)
            .setParameter("id", id)
            .getResultList();
    }
}
