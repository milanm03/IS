package com.ejb.services.impl;

import java.util.List;



import javax.ejb.Stateless;
import javax.persistence.EntityManager;

import javax.persistence.PersistenceContext;

import com.jpa.*;
import com.ejb.services.*;

@Stateless
public class ServerServiceImpl implements ServerService {
    @PersistenceContext(unitName = "ObezbedjenjeApplication")
    private EntityManager em;

    public void addServer(String naziv, String adresa) {
        Server ser = new Server(naziv, adresa);
        em.persist(ser);  // ne treba begin/commit
    }

    public void updateServer(int ServerId, String naziv, String adresa) {
        Server ser = em.find(Server.class, ServerId);
        if (ser != null) {
            ser.setAdresa(adresa);
            ser.setNaziv(naziv);
            
        }
    }

    public void deleteServer(int ServerId) {
        Server ser = em.find(Server.class, ServerId);
        if (ser != null) {
            em.remove(ser);
        }
    }

    public Server getServer(int id) {
        return em.createQuery(
            "SELECT s FROM Server s LEFT JOIN FETCH s.listaSnimaka WHERE s.idserver = :id", Server.class)
            .setParameter("id", id)
            .getSingleResult();
    }



    @Override
    public Server getServerNaziv(String naziv) {
        List<Server> serveri = em.createQuery("SELECT s FROM Server s", Server.class).getResultList();
        for (Server s : serveri) {
            if (s.getNaziv().equals(naziv))  // koristi equals, ne == za String poređenje
                return s;
        }
        return null;
    }

    @Override
    public List<Server> getServeri() {
        return em.createQuery("SELECT s FROM Server s", Server.class).getResultList();
    }
}
