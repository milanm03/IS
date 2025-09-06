package com.gui.controllers;
import java.util.List;

import com.ejb.services.*;
import com.jpa.*;


import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;

@ManagedBean
public class ZaposleniController {

	private String ime="";
	private String prezime="";
	private String status="";
	private String lokacija="";
	private Objekat objekat=new Objekat();
	
	private Zaposleni z=new Zaposleni();
	
	private int bid=0;
	private int uid=0;
	private String novoIme="";
	private String novoPrezime="";
	private String noviStatus="";
	private String novaLokacija="";
	private int noviObjekatId;
	private Objekat noviObjekat=new Objekat();
	
	@EJB
	private ZaposleniService service;
	@EJB
	private ObjekatService serviceO;
	
	public Zaposleni getZaposleni()
	{
		return z;
	}
	public void setZaposleni(Zaposleni z)
	{
		this.z=z;
	}
	public String getIme()
    {
    	return ime;
    }
    public String getPrezime()
    {
    	return prezime;
    }
    public void setIme(String ime)
    {
    	this.ime=ime;
    }
    public void setPrezime(String prezime)
    {
    	this.prezime=prezime;
    }
    public String getStatus()
    {
    	return status;
    }
    public void setStatus(String status)
    {
    	this.status=status;
    }
    public String getLokacija()
    {
    	return lokacija;
    }
    public void setLokacija(String lokacija)
    {
    	this.lokacija=lokacija;
    }
    public Objekat getObjekat()
    {
    	return objekat;
    }
    public void setObjekat(int id)
    {
    	Objekat o=serviceO.GetObjekat(id);
    	this.objekat=o;
    }
    public String getNovoIme()
    {
    	return novoIme;
    }
    public String getNovoPrezime()
    {
    	return novoPrezime;
    }
    public void setNovoIme(String novoIme)
    {
    	this.novoIme=novoIme;
    }
    public void setNovoPrezime(String novoPrezime)
    {
    	this.novoPrezime=novoPrezime;
    }
    public String getNoviStatus()
    {
    	return noviStatus;
    }
    public void setNoviStatus(String status)
    {
    	this.noviStatus=status;
    }
    public String getNovaLokacija()
    {
    	return novaLokacija;
    }
    public void setNovaLokacija(String lokacija)
    {
    	this.novaLokacija=lokacija;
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
   public int getNoviObjekatId() {
       return noviObjekatId;
   }

   public void setNoviObjekatId(int noviObjekatId) {
       this.noviObjekatId = noviObjekatId;
   }
   public Objekat getNoviObjekat()
   {
	   return noviObjekat;
   }
   public void setNoviObjekat(int id)
   {
	   Objekat o=serviceO.GetObjekat(id);
	   this.noviObjekat=o;
   }
   
   public void addZaposleni(String ime,String prezime,String status,String lokacija,int id)
   {
	  service.addZaposleni(ime, prezime, status, lokacija, id); 
   }
   public void deleteZaposleni(int did)
   {
	   service.deleteZaposleni(did);
   }
   public void updateZaposleni(int uid, String ime, String prezime, String status, String lokacija, int objekatId) {
       service.updateZaposleni(uid, ime, prezime, status, lokacija, objekatId);
   }

   public void ObavestiZaposlene()
   {
	   service.ObavestiZaposlene(bid);
   }
   public List<Zaposleni>getSveZaposleni()
   {
	   List<Zaposleni>listZ=service.listaZaposlenih();
	   return listZ;
   }
   public List<Objekat> getListaObjekata() {
	    return serviceO.listaObjekata();
	}
   
}