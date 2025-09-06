package com.gui.controllers;
import java.util.List;

import com.ejb.services.*;
import com.jpa.*;


import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;

@ManagedBean
public class ObjekatController 
{
	private String naziv="";
	private String adresa="";
	private String brojtelefona="";
	private boolean status=false;
	private Masina masina=new Masina();
	
	private Objekat o=new Objekat();
	
	private int bid=0;
	private int uid=0;
	private String noviNaziv="";
	private String novaAdresa="";
	private String noviBrojTelefona="";
	private boolean noviStatus=false;
	private int novaMasinaId=0;
	private Masina novaMasina=new Masina();
	
	@EJB
	private ObjekatService service;
	@EJB
	private MasinaService serviceMas;
	public Objekat getObjekat()
	{
		return o;
	}
	public void setObjekat(Objekat o)
	{
		this.o=o;
	}
	public String getNaziv()
	{
		return this.naziv;
	}
	public void setNaziv(String naziv)
	{
		this.naziv=naziv;
	}
	public String getAdresa()
	{
		return adresa;
	}
	public void setAdresa(String adresa)
	{
		this.adresa=adresa;
	}
	public String getBrojTelefona()
	{
		return brojtelefona;
	}
	public void setBrojTelefona(String brojtelefona)
	{
		this.brojtelefona=brojtelefona;
	}
	public boolean getStatus()
	{
		return status;
	}
	public void setStatus(boolean status)
	{
		this.status=status;
	}
	public Masina getMasina()
	{
		return masina;
	}
	public void setMasina(int masinaid)
	{
		Masina masinaS=serviceMas.getMasina(masinaid);
		this.masina=masinaS;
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
	public String getNoviNaziv()
	{
		return this.noviNaziv;
	}
	public void setNoviNaziv(String noviNaziv)
	{
		this.noviNaziv=noviNaziv;
	}
	public String getNovaAdresa()
	{
		return novaAdresa;
	}
	public void setNovaAdresa(String novaAdresa)
	{
		this.novaAdresa=novaAdresa;
	}
	public String getNoviBrojTelefona()
	{
		return noviBrojTelefona;
	}
	public void setNoviBrojTelefona(String novibrojtelefona)
	{
		this.noviBrojTelefona=novibrojtelefona;
	}
	public boolean getNoviStatus()
	{
		return noviStatus;
	}
	public void setNoviStatus(boolean noviStatus)
	{
		this.noviStatus=noviStatus;
	}
	public Masina getNovaMasina()
	{
		return novaMasina;
	}
	public int getNovaMasinaId()
	{
		return novaMasinaId;
	}
	public void setNovaMasinaId(int novaMasinaId)
	{
		this.novaMasinaId=novaMasinaId;
	}
	public void setNovaMasina(Masina novaMasina) {
	    this.novaMasina = novaMasina;
	}

	public void addObjekat(String naziv,String adresa,String brojTel,boolean status,int id)
	{
		service.addObjekat(naziv, adresa, brojTel, status,id);
	}
	public void deleteObjekat(int did)
	{
		service.deleteObjekat(did);
	}
	public void UpdateObjekat(int uid,String naziv,String adresa,String brojTel,boolean status,int id)
	{
		service.updateObjekat(uid, naziv, adresa, brojTel, status, id);
	}
	public List<Objekat>getObjekti()
	{
		List<Objekat>listO=service.listaObjekata();
		return listO;
	}
	public List<Zaposleni>getZaposleniUObjektu(int id)
	{
		List<Zaposleni>listZ=service.listaZaposlenih(id);
		return listZ;
	}
	public List<Masina>getListaMasina()
	{
		return serviceMas.listaMasina();
	}
}
