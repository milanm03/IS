package Entities;


import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.TableGenerator;

@Entity
@Table(name="snimak")
public class Snimak 
{
	@TableGenerator(name = "snimak_gen", table = "id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", allocationSize = 1, pkColumnValue = "snimak_gen")
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE,generator="snimak_gen")
	@Column(name = "idsnimak", updatable = false, nullable = false)
	private int idsnimak;
	@Column(name="ObjekatId")
	private int ObjekatId;
	@Column(name="poslato")
	private boolean poslato;
	@Column(name="DatumSnimanja")
	private String datumSnimanja;
	@Column(name="PutanjaDoSnimka")
	private String putanja;
	@ManyToOne
	@JoinColumn(name="idobjekta")
	private Objekat objekat;
	@ManyToOne
	@JoinColumn(name="masinaId")
	private Masina masina;
	@ManyToOne
	@JoinColumn(name="idServer")
	private Server server;
	public Snimak() {}
	public Snimak(int objekatId,String vremeProvale, String putanja,Objekat o,boolean poslato,Server s,Masina m) {
		this.ObjekatId=objekatId;
		this.datumSnimanja=vremeProvale;
		this.putanja=putanja;
		this.objekat=o;
		this.poslato=poslato;
		this.masina=m;
		this.server=s;
	}
	
	
	
	public int GetSnimakId()
	{
		return idsnimak;
	}
	public void SetSnimakId(int id)
	{
		this.idsnimak=id;
	}
	public int GetObjekatId()
	{
		return ObjekatId;
	}
	public void SetObjekatId(int id)
	{
		this.ObjekatId=id;
	}
	public boolean GetPoslato()
	{
		return poslato;
	}
	public void SetPoslato(boolean poslato)
	{
		this.poslato=poslato;
	}
	public String GetDatumSnimanja()
	{
		return this.datumSnimanja;
	}
	public void SetDatumSnimanja(String datum)
	{
		this.datumSnimanja=datum;
	}
	
	public String GetPutanjaDoSnimka()
	{
		return putanja;
	}
	public void SetPutanjaDoSnimka(String putanja)
	{
		this.putanja=putanja;
	}
	public Objekat getObjekat()
	{
		return objekat;
	}
	public void SetObjekat(Objekat obj)
	{
		this.objekat=obj;
	}
}
