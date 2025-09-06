package Services;

import java.util.List;

import Entities.Zaposleni;

public interface ZaposleniService {
	public void addZaposleni(String ime,String prezime,String status,String lokacija,int objId);
	public void updateZaposleni(int IdZaposlenog,String ime,String prezime,String status,String lokcaija,int objId);
	public void deleteZaposleni(int IdZaposlenog);
	public List<Zaposleni>listaZaposlenih();
	public Zaposleni getZaposleni(int Id);
	public Zaposleni getZaposleniImePrezime(String ime,String prezime);
	public void ObavestiZaposlene(int objekatId);
}
