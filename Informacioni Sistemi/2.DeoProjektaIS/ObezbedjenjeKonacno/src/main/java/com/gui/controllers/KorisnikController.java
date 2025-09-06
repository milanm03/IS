package com.gui.controllers;


import java.util.List;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;


import com.ejb.services.KorisnikService;
import com.jpa.Korisnik;

@ManagedBean
public class KorisnikController{
	
    private String ime="";
    private String prezime="";
    private String telefon="";
    private String email="";

    private Korisnik noviKorisnik = new Korisnik();
   
    private int bid=0;
    private int uid=0;
    private String novoIme="";
    private String novoPrezime="";
    private String noviTelefon="";
    private String noviEmail="";
    @EJB
    private KorisnikService korisnikService;

    public Korisnik getKorisnik()
    {
    	return this.noviKorisnik;
    }
    public void setKorisnik(Korisnik k)
    {
    	this.noviKorisnik=k;
    }
    public String getIme()
    {
    	return ime;
    }
    public String getPrezime()
    {
    	return prezime;
    }
    public String getTelefon()
    {
    	return telefon;
    }
    public String getEmail()
    {
    	return email;
    }
    public void setEmail(String email)
    {
    	this.email=email;
    }
    public void setIme(String ime)
    {
    	this.ime=ime;
    }
    public void setPrezime(String prezime)
    {
    	this.prezime=prezime;
    }
    public void setTelefon(String brojtelefona)
    {
    	this.telefon=brojtelefona;
    }
    public int getBid()
    {
    	return bid;
    }
    public void setBid(int bid)
    {
    	this.bid=bid;
    }
    public int getUid()
    {
    	return uid;
    }
   public void setUid(int uid)
   {
	   this.uid=uid;
   }
   public String getNovoIme() 
	{
		return novoIme;
	}
	public String getNovoPrezime() 
	{
		return novoPrezime;
	}
	
	public void setNovoIme(String uime) 
	{
		this.novoIme = uime;
	}
	
	public void setNovoPrezime(String uprezime) 
	{
		this.novoPrezime = uprezime;
	}
	
	public String getNoviEmail() 
	{
		return noviEmail;
	}
	
	public void setNoviEmail(String noviEmail) 
	{
		this.noviEmail = noviEmail;
	}
	
	public String getNoviTelefon() 
	{
		return noviTelefon;
	}
	public void setNoviTelefon(String noviTelefon) 
	{
		this.noviTelefon = noviTelefon;
	}
	
	public void addKorisnik(String ime,String prezime,String telefon,String email)
	{
		korisnikService.addKorisnik(ime, prezime, telefon, email);
	}
	public void deleteKorisnik(int did)
	{
		korisnikService.deleteKorisnik(did);
	}
	public void updateKorisnik(int uid,String ime,String prezime,String telefon,String email)
	{
		korisnikService.updateKorisnik(uid,ime,prezime,telefon,email);
	}
	public List<Korisnik>getKorisnici()
	{
		List<Korisnik>listK=korisnikService.listaKorisnika();
		return listK;
	}
	
}
