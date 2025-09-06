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
@Table(name="zaposleni")
public class Zaposleni 
{
	@TableGenerator(name = "zaposleni_gen", table = "id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", allocationSize = 1, pkColumnValue = "zaposleni_gen")
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE,generator="zaposleni_gen")
	@Column(name = "idzaposleni", updatable = false, nullable = false)
	private int idzaposleni;
	@ManyToOne
	@JoinColumn(name="objekatId")
	private Objekat objekat;
	@Column(name="Ime")
	private String ime;
	@Column(name="Prezime")
	private String Prezime;
	@Column(name="Status")
	private String status;
	@Column(name="Lokacija")
	private String lokacija;
	
	public Zaposleni() {}
	public Zaposleni(Objekat objekat,String ime,String prezime,String status,String lokacija)
	{
		this.objekat=objekat;
		this.ime=ime;
		this.Prezime=prezime;
		this.status=status;
		this.lokacija=lokacija;
	}
	public Objekat getObjekat()
	{
		return objekat;
	}
	public void setObjekat(Objekat obj)
	{
		this.objekat=obj;
	}
	public int GetZaposleniId()
	{
		return idzaposleni;
	}
	public void SetZaposleniId(int id)
	{
		this.idzaposleni=id;
	}
	public String getIme()
	{
		return ime;
	}
	public void SetIme(String Ime)
	{
		this.ime=Ime;
	}
	public String getPrezime()
	{
		return Prezime;
	}
	public void SetPrezime(String prezime)
	{
		this.Prezime=prezime;
	}
	public String getStatus()
	{
		return status;
	}
	public void SetStatus(String status)
	{
		this.status=status;
	}
	public String getLokacija()
	{
		return lokacija;
	}
	public void SetLokacija(String lokacija)
	{
		this.lokacija=lokacija;
	}
}
