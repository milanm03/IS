package Services;

import java.util.List;

import Entities.Objekat;

public interface ObjekatService {
	public void addObjekat(String naziv,String adresa,String brojTelefona,boolean status,int masinaId);
	public void updateObjekat(int IdObjekta,String naziv,String adresa,String brojTelefona,boolean status,int masinaId);
	public void deleteObjekat(int IdObjekta);
	public List<Objekat>listaObjekata();
	public Objekat GetObjekat(int Id);
	public Objekat GetObjekatIme(String Ime);
}
