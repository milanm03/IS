package Services;
import java.util.*;


import Entities.Masina;
public interface MasinaService {
	public void addMasina(String lokacija,int Id_servera);
	public void updateMasina(int masinaId,String lokacija,int Id_servera);
	public void deleteMasina(int masinaId);
	public List<Masina>listaMasina();
	public Masina getMasina(int Id);
	public Masina getMasinaLokacija(String lok);
}
