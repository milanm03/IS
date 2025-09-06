package Services;


import java.util.List;

import Entities.Masina;
import Entities.Server;
import Entities.Snimak;

public interface SnimakService {
	public void addSnimak(int objId,String vreme,String putanja,int idServera,int idMasina);
	public void updateSnimak(int IdSnimka,int ObjekatId,String vremeSnimanja,String putanja,boolean poslato);
	public void deleteSnimak(int IdSnimka);
	public List<Snimak>listaSnimaka();
	public List<Snimak>listaSnimakaPoObjektu(int ObjId);
	public Snimak GetSnimak(int Id);
	public List<Snimak> GetSnimakObjNaziv(String naziv);
	public void posaljiSnimkeNaServer(List<Snimak>snimci);
	public void cuvajSnimkeNaMasini(List<Snimak>snimci);
	public boolean posaljiNaServer(Snimak snimak, Server server);
	public boolean posaljiNaMasinu(Snimak snimak,Masina masina);
}
