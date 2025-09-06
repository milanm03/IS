package Entities;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.TableGenerator;

@Entity
@Table(name="korisnik")
public class Korisnik 
{
	@TableGenerator(name = "korisnik_gen", table = "id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", allocationSize = 1, pkColumnValue = "korisnik_gen")
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE,generator="korisnik_gen")
	@Column(name = "idkorisnik", updatable = false, nullable = false)
	private int idkorisnik;
	@Column(name="Ime")
	private String ime;
	@Column(name="Prezime")
	private String prezime;
	@Column(name="Telefon")
	private String telefon;
	@Column(name="Email")
	private String email;
	
	public Korisnik() {}
	
	public Korisnik(String Ime,String Prezime,String Telefon,String Email)
	{
		this.ime=Ime;
		this.prezime=Prezime;
		this.telefon=Telefon;
		this.email=Email;
	}
	public int getIdKorisnika()
	{
		return idkorisnik;
	}
	public void SetIdKorisnik(int Id)
	{
		this.idkorisnik=Id;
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
		return prezime;
	}
	public void SetPrezime(String prezime)
	{
		this.prezime=prezime;
	}
	public String getTelefon()
	{
		return telefon;
	}
	public void SetTelefon(String telefon)
	{
		this.telefon=telefon;
	}
	public String getEmail()
	{
		return email;
	}
	public void SetEmail(String email)
	{
		this.email=email;
	}
}
