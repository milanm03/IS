package com.gui.controllers;


import java.util.List;


import com.ejb.services.ServerService;
import com.jpa.Server;


import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;

@ManagedBean
public class ServerController 
{
	private String naziv="";
	private String adresa="";
	private Server s = new Server();
	private int bid=0;
	private int uid=0;
	private String noviNaziv="";
	private String novaAdresa="";
	
	@EJB
	private ServerService service;
	
	public Server getServer()
	{
		return this.s;
	}
	public void setServer(Server s)
	{
		this.s=s;
	}
	public String getNaziv()
	{
		return this.naziv;
	}
	public String getAdresa()
	{
		return this.adresa;
	}
	public void setNaziv(String naziv)
	{
		this.naziv=naziv;
	}
	public void setAdresa(String adresaServera)
	{
		this.adresa=adresaServera;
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
		return noviNaziv;
	}
	public void setNoviNaziv(String noviNaziv)
	{
		this.noviNaziv=noviNaziv;
	}
	public String getNovaAdresa()
	{
		return novaAdresa;
	}
	public void setNovaAdresa(String uAdresaServera)
	{
		this.novaAdresa=uAdresaServera;
	}
	public void addServer(String naziv,String adresaServera)
	{
		service.addServer(naziv, adresaServera);
	}
	public void deleteServer(int did)
	{
		service.deleteServer(did);
	}
	public void updateServer(int uid,String naziv,String adresa)
	{
		service.updateServer(uid, naziv, adresa);
	}
	public List<Server>getServeri()
	{
		List<Server>listS=service.getServeri();
		return listS;
	}
}
