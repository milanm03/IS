package Services;

import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import Entities.Masina;
import Entities.Objekat;
@Remote(MasinaService.class)
@Stateless
public class ObjekatServiceImpl implements ObjekatService {
private EntityManager em;
	
	public ObjekatServiceImpl()
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("ObezbedjenjePU");
		this.em=emf.createEntityManager();
	}

	
	public void addObjekat(String naziv, String adresa, String brojTelefona, boolean status,int masinaId) {
		Masina mas=em.find(Masina.class,masinaId);
		Objekat objekat=new Objekat(naziv,adresa,brojTelefona,status,mas);
		em.getTransaction().begin();
		em.persist(objekat);
		em.getTransaction().commit();	
		}

	
	public void updateObjekat(int IdObjekta, String naziv, String adresa, String brojTelefona, boolean status,int masinaId) {
	
		Masina mas=em.find(Masina.class, masinaId);
		Objekat objekat=em.find(Objekat.class, IdObjekta);
		objekat.SetAdresaObjekta(adresa);
		objekat.SetBrojTelefonaObjekta(brojTelefona);
		objekat.SetNazivObjekta(naziv);
		objekat.SetStatusObjekta(status);
		objekat.SetMasina(mas);
		em.getTransaction().begin();
		em.refresh(objekat);
		em.getTransaction().commit();
	}

	
	public void deleteObjekat(int IdObjekta) 
	{
		Objekat objekat=em.find(Objekat.class, IdObjekta);
		em.getTransaction().begin();
		em.remove(objekat);
		em.getTransaction().commit();
	}

	
	public List<Objekat> listaObjekata() {
		List<Objekat>sviObjekti=em.createQuery("SELECT o FROM Objekat o",Objekat.class).getResultList();
		return sviObjekti;
	}

	
	public Objekat GetObjekat(int Id)
	{
		Objekat o=em.find(Objekat.class,Id);
		return o;
	}
	public Objekat GetObjekatIme(String Ime)
	{
		List<Objekat>objekti=em.createQuery("SELECT o FROM Objekat o",Objekat.class).getResultList();
		for(int i=0;i<objekti.size();i++)
		{
			if(objekti.get(i).getNaziv()==Ime)
				return objekti.get(i);
		}
		return null;
	}
}
