package com.ejb.services.impl;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

import com.jpa.*;
import com.ejb.services.*;

@Stateless
public class KorisnikServiceImpl implements KorisnikService {

    @PersistenceContext(unitName = "ObezbedjenjeApplication")
    private EntityManager em;

    public void addKorisnik(String ime, String prezime, String telefon, String email) {
        Korisnik korisnik = new Korisnik(ime, prezime, telefon, email);
        em.persist(korisnik);
    }

    public void updateKorisnik(int IdKorisnika, String ime, String prezime, String telefon, String email) {
        Korisnik k = em.find(Korisnik.class, IdKorisnika);
       	k.setIme(ime);
        k.setPrezime(prezime);
        k.setTelefon(telefon);
        k.setEmail(email);
        em.merge(k);
    }

    public void deleteKorisnik(int IdKorisnika) {
        Korisnik korisnik = em.find(Korisnik.class, IdKorisnika);
        em.remove(korisnik);
    }

    public List<Korisnik> listaKorisnika() {
        return em.createQuery("SELECT k FROM Korisnik k", Korisnik.class).getResultList();
    }

    public Korisnik GetKorisnik(int Id) {
        return em.find(Korisnik.class, Id);
    }
    public Korisnik GetKorisnikImePrezime(String ime, String prezime) {
        try {
            return em.createQuery(
                    "SELECT k FROM Korisnik k WHERE k.ime = :ime AND k.prezime = :prezime", Korisnik.class)
                    .setParameter("ime", ime)
                    .setParameter("prezime", prezime)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

 
}