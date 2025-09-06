package com.gui.controllers;


import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;


import com.jpa.*;

import com.ejb.services.MasinaService;
import com.ejb.services.ObjekatService;
import com.ejb.services.ServerService;
import com.ejb.services.SnimakService;

@ManagedBean
public class SnimakKontroller 
{
	private boolean poslato=false;
	private String datumSnimanja="";
	private Objekat objekat=new Objekat();
	private Masina masina=new Masina();
	private Server server=new Server();
	private int objekatId;
	private String putanja="";
	private Snimak s=new Snimak();
	
	private int bid;
	private int uid;
	private boolean novoPoslato=false;
	private String noviDatumSnimanja="";
	private Objekat noviObjekat=new Objekat();
	private Masina novaMasina=new Masina();
	private Server noviServer=new Server();
	private String novaPutanja="";
	private int noviObjekatId;
	private int novaMasinaId;
	private List<Masina>listaMasina;
	private int noviServerId;
	private List<Server>listaServera;
	@EJB
	private ServerService serviceServer;
	@EJB
	private SnimakService service;
	@EJB
	private MasinaService serviceM;
	@EJB
	private ObjekatService serviceO;
	
	
	public Snimak getSnimak()
	{
		return s;
	}
	public void setSnimak(int id)
	{
		this.s=service.GetSnimak(id);
	}
	public int getNoviServerId()
	{
		return noviServerId;
	}
	public void setNoviServerId(int noviServerId)
	{
		this.noviServerId=noviServerId;
	}
	public String getDatumSnimanja()
	{
		return datumSnimanja;
	}
	public void setDatumSnimanja(String datum)
	{
		this.datumSnimanja=datum;
	}
	public boolean getPoslato()
	{
		return poslato;
	}
	public void setPoslato(boolean poslato)
	{
		this.poslato=poslato;
	}
	public int getObjekatId()
	{
		return objekatId;
	}
	public void setObjekatId(int id)
	{
		this.objekatId=id;
	}
	public Objekat getObjekat()
	{
		return objekat;
	}
	public void setObjekat(int id)
	{
		this.objekat=serviceO.GetObjekat(id);
	}
	public Masina getMasina()
	{
		return masina;
	}
	public void setMasina(int id)
	{
		this.masina=serviceM.getMasina(id);
	}
	public Server getServer()
	{
		return server;
	}
	public void setServer(int id)
	{
		this.server=serviceServer.getServer(id);
	}
	public String getPutanja()
	{
		return putanja;
	}
	public void setPutanja(String putanja)
	{
		this.putanja=putanja;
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
	public int getNovaMasinaId() {
	    return novaMasinaId;
	}

	public void setNovaMasinaId(int novaMasinaId) {
	    this.novaMasinaId = novaMasinaId;
	}
	public String getNoviDatumSnimanja()
	{
		return noviDatumSnimanja;
	}
	public void setNoviDatumSnimanja(String datum)
	{
		this.noviDatumSnimanja=datum;
	}
	public boolean getNovoPoslato()
	{
		return novoPoslato;
	}
	public void setNovoPoslato(boolean poslato)
	{
		this.novoPoslato=poslato;
	}
	public int getNoviObjekatId()
	{
		return noviObjekatId;
	}
	public void setNoviObjekatId(int id)
	{
		this.noviObjekatId=id;
	}
	public Objekat getNoviObjekat()
	{
		return noviObjekat;
	}
	public void setNoviObjekat(int id)
	{
		this.noviObjekat=serviceO.GetObjekat(id);
	}

	public Masina getNovaMasina() {
	    return novaMasina;
	}

	public void setNovaMasina(int id) {
	    this.novaMasina = serviceM.getMasina(id);
	}
	public Server getNoviServer()
	{
		return noviServer;
	}
	public void setNoviServer(int id)
	{
		this.noviServer=serviceServer.getServer(id);
	}
	public String getNovaPutanja()
	{
		return novaPutanja;
	}
	public void setNovaPutanja(String putanja)
	{
		this.novaPutanja=putanja;
	}
	public void addSnimak(String vreme,int Objekatid,int idMas,int idServera,String putanja)
	{
		service.addSnimak(Objekatid, vreme, putanja, idServera, idMas);
	}
	public void deleteSnimak(int id)
	{
		service.deleteSnimak(id);
	}
	public void updateSnimak(int id, String vreme, int objekatId, boolean poslato, String putanja, int masinaId, int serverId) {
	    service.updateSnimak(id, objekatId, vreme, putanja, poslato, masinaId, serverId);
	}

	public List<Snimak>getSnimci()
	{
		return service.listaSnimaka();
	}
	public List<Snimak>getSnimciPoObjektu(int id)
	{
		return service.listaSnimakaPoObjektu(id);
	}
	public void posaljiNaServer(int idSnimak) {
	    Snimak snimak = service.GetSnimak(idSnimak);
	    List<Snimak> lista = new ArrayList<>();
	    lista.add(snimak);
	    service.posaljiSnimkeNaServer(lista);
	}
	public void cuvajSnimkeNaMasini(Integer idSnimak) {
	    Snimak snimak = service.GetSnimak(idSnimak);
	    List<Snimak> lista = new ArrayList<>();
	    lista.add(snimak);
	    service.cuvajSnimkeNaMasini(lista);
	}

	public List<Masina>getListaMasina()
	{
		return serviceM.listaMasina();
	}
	public void setListaMasina(List<Masina>listaMasina)
	{
		this.listaMasina=listaMasina;
	}
	public List<Server>getListaServera()
	{
		return serviceServer.getServeri();
	}
	public void setListaServera(List<Server>listaServera)
	{
		this.listaServera=listaServera;
	}
	}
