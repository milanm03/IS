package Entities;
import java.util.*;


import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.TableGenerator;

@Entity
@Table(name="Server")
public class Server {
	@TableGenerator(name = "server_gen", table = "id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", allocationSize = 1, pkColumnValue = "server_gen")
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE,generator="server_gen")
	@Column(name = "idserver", updatable = false, nullable = false)
	private int idserver;
	@Column(name="Naziv")
	private String naziv;
	@Column(name="adresaServera")
	private String adresaServera;
	@OneToMany(mappedBy="server")
	private List<Snimak>snimci;
	public Server() {}
	public Server(String naziv,String adresa)
	{
		this.naziv=naziv;
		this.adresaServera=adresa;
	}
	public int getServerId()
	{
		return idserver;
	}
	public String getNaziv()
	{
		return naziv;
	}
	public void SetNaziv(String naziv)
	{
		this.naziv=naziv;
	}
	public String getAdresaServera()
	{
		return adresaServera;
	}
	public void setAdresaServera(String adresa)
	{
		this.adresaServera=adresa;
	}
	
	public List<Snimak> getSnimci() {
		return snimci;
	}
	@ElementCollection
	public void setSnimci(List<Snimak> snimci) {
		this.snimci = snimci;
	}
}
