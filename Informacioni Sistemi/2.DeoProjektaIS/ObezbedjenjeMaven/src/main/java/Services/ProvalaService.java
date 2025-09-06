package Services;


import java.util.List;

import Entities.Provala;

public interface ProvalaService {
	public void addProvala(int ObjekatId,String vremeProvale,String opis);
	public void updateProvala(int ProvalaId,int ObjekatId,String vremeProvale,String opis);
	public void removeProvala(int ProvalaId);
	public List<Provala>sveProvale();
	public List<Provala>sveProvalePoObjektu(int objId);
	public Provala GetProvala(int Id);
	public Provala GetProvalaImeObj(String ime);
}
