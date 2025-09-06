package Entities;
import java.util.*;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.TableGenerator;

@Entity
@Table(name="objekat")
public class Objekat 
{
	@TableGenerator(name = "objekat_gen", table = "id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", allocationSize = 1, pkColumnValue = "objekat_gen")
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE,generator="objekat_gen")
	@Column(name = "idobjekat", updatable = false, nullable = false)
	private int idobjekat;
	@Column(name="Naziv")
	private String naziv;
	@Column(name="Adresa")
	private String adresa;
	@Column(name="BrojTelefona")
	private String brojtelefona;
	@Column(name="Status")
	private boolean status;
	@ManyToOne
	@JoinColumn(name="masinaId")
	private Masina masina;
	@OneToMany(mappedBy="objekat")
	private List<Zaposleni>zaposleni;
	public Objekat()
	{
		
	}
	public Objekat(String Naziv,String Adresa,String BrojTelefona,boolean status,Masina mas)
	{
		this.naziv=Naziv;
		this.adresa=Adresa;
		this.brojtelefona=BrojTelefona;
		this.status=status;
		this.masina=mas;
	}
	public int getIdObjekat()
	{
		return this.idobjekat;
	}
	public void SetIdObjekta(int IdObjekta)
	{
		this.idobjekat=IdObjekta;
	}
	public String getNaziv()
	{
		return naziv;
	}
	public void SetNazivObjekta(String Naziv)
	{
		this.naziv=Naziv;
	}
	public String getAdresa()
	{
		return adresa;
	}
	public void SetAdresaObjekta(String Adresa)
	{
		this.adresa=Adresa;
	}
	public String getBrojTelefona()
	{
		return brojtelefona;
	}
	public void SetBrojTelefonaObjekta(String BrojTelefona)
	{
		this.brojtelefona=BrojTelefona;
	}
	public boolean getStatusObjekta()
	{
		return status;
	}
	public void SetStatusObjekta(boolean status)
	{
		this.status=status;
	}
	public Masina getMasina()
	{
		return this.masina;
	}
	public void SetMasina(Masina mas)
	{
		this.masina=mas;
	}
	public List<Zaposleni> getZaposleni() {
		return zaposleni;
	}
	public void setZaposleni(List<Zaposleni> zaposleni) {
		this.zaposleni = zaposleni;
	}
}
