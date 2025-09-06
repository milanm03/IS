package com.jpa;
import java.util.*;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.TableGenerator;

@Entity
@Table(name="masina")
public class Masina {
	@TableGenerator(name = "masina_gen", table = "id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", allocationSize = 1, pkColumnValue = "masina_gen")
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE,generator="masina_gen")
	@Column(name = "idmasina", updatable = false, nullable = false)
	private int idmasina;
	@Column(name="Lokacija")
	private String lokacija;
	@ManyToOne
	@JoinColumn(name="serverId")
	private Server server;
	@OneToMany(mappedBy="masina", fetch=FetchType.EAGER)
	private List<Snimak> snimci;
	
	public Masina() {}
	public Masina(String lokacija,Server server)
	{
		this.lokacija=lokacija;
		this.server=server;
	}
	public int getIdMasina() {
	    return idmasina;
	}
	public void setIdMasina(int id)
	{
		this.idmasina=id;
	}

	public String getLokacija()
	{
		return lokacija;
	}
	public void setLokacija(String lok)
	{
		this.lokacija=lok;
	}
	public Server getServer()
	{
		return server;
	}
	public void setServer(Server serv)
	{
		this.server=serv;
	}
	public List<Snimak> getSnimci() {
		return snimci;
	}
	public void setSnimci(List<Snimak> snimci) {
		this.snimci = snimci;
	}
}
