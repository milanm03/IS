package com.gui.controllers;



import java.util.List;

import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;

import com.ejb.services.ObjekatService;
import com.ejb.services.ProvalaService;
import com.jpa.Objekat;
import com.jpa.Provala;

@ManagedBean
public class ProvalaController {

	private String datumProvale="";
	private String opis="";
	private Objekat objekat=new Objekat();
	
	private Provala provala=new Provala();
	
	private int bid=0;
	private int uid=0;
	private String noviDatumProvale="";
	private String noviOpis="";
	private Objekat noviObjekat=new Objekat();
	private int izabraniObjekatId;
	private List<Objekat> listaObjekata;
	@EJB
	private ProvalaService service;
	@EJB 
	private ObjekatService serviceO;
	public int getIzabraniObjekatId() {
	    return izabraniObjekatId;
	}

	public void setIzabraniObjekatId(int izabraniObjekatId) {
	    this.izabraniObjekatId = izabraniObjekatId;
	    if (izabraniObjekatId != 0) {
	        this.objekat = serviceO.GetObjekat(izabraniObjekatId);
	    }
	}

	// getter za listu objekata
	public List<Objekat> getListaObjekata() {
	    if (listaObjekata == null) {
	        listaObjekata = serviceO.listaObjekata(); // Metoda koja vraća listu svih objekata
	    }
	    return listaObjekata;
	}
	public Provala getProvala()
	{
		return provala;
	}
	public void setProvala(Provala p)
	{
		this.provala=p;
	}
	public String getDatumProvale()
	{
		return datumProvale;
	}
	public void setDatumProvale(String vreme)
	{
		this.datumProvale=vreme;
	}
	public String getOpis()
	{
		return opis;
	}
	public void setOpis(String opis)
	{
		this.opis=opis;
	}
	public Objekat getObjekat()
	{
		return objekat;
	}
	
	public void setObjekat(int objId)
	{
		this.objekat=serviceO.GetObjekat(objId);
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
	public String getNoviDatumProvale()
	{
		return noviDatumProvale;
	}
	public void setNoviDatumProvale(String novoVremeProvale)
	{
		this.noviDatumProvale=novoVremeProvale;
	}
	public String getNoviOpis()
	{
		return noviOpis;
	}
	public void setNoviOpis(String noviOpis)
	{
		this.noviOpis=noviOpis;
	}
	public Objekat getNoviObjekat()
	{
		return noviObjekat;
	}
	public void setNoviObjekat(Objekat obj) {
	    this.noviObjekat = obj;
	}
	public void setNoviObjekat(int id)
	{
		this.noviObjekat=serviceO.GetObjekat(id);
	}
	public void addProvala(String vreme, String opis, int id) {
	    try {
	        service.addProvala(id, vreme, opis);
	    } catch (IllegalArgumentException e) {
	        
	        FacesContext.getCurrentInstance().addMessage(null,
	            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Greška!", e.getMessage()));
	    }
	}

	public void deleteProvala(int id)
	{
		service.removeProvala(id);
	}
	public void updateProvala(int id,String vreme,String opis,int IdObj)
	{
		service.updateProvala(id, IdObj, vreme, opis);
	}
	public List<Provala>getListProvala()
	{
		return service.sveProvale();
	}
	public List<Provala>getListProvalaPoObjektu(int id)
	{
		return service.sveProvalePoObjektu(id);
	}

	
}
