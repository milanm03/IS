package Services;
import java.util.*;



import Entities.Korisnik;

public interface KorisnikService
{
	public void addKorisnik(String ime,String prezime,String telefon,String Email);
	public void updateKorisnik(int IdKorisnika,String ime,String prezime,String telefon,String Email);
	public void deleteKorisnik(int IdKorisnika);
	public List<Korisnik>listaKorisnika();
	public Korisnik GetKorisnik(int Id);
	public Korisnik GetKorisnikImePrezime(String Ime,String Prezime);
}
