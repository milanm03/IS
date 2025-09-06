package Services;

import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import Entities.Masina;
import Entities.Server;
@Remote(ServerService.class)
@Stateless
public class MasinaServiceImpl implements MasinaService {
private EntityManager em;
	
	public MasinaServiceImpl()
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("ObezbedjenjePU");
		this.em=emf.createEntityManager();
	}

	
	public void addMasina(String lokacija, int Id_servera) {
		Server ser=em.find(Server.class, Id_servera);
		Masina mas=new Masina(lokacija,ser);
		em.getTransaction().begin();
		em.persist(mas);
		em.getTransaction().commit();
	}

	
	public void updateMasina(int masinaId, String lokacija, int Id_servera) {
			Server ser=em.find(Server.class, Id_servera);
			Masina mas=em.find(Masina.class, masinaId);
			mas.setLokacija(lokacija);
			mas.setServer(ser);
			em.getTransaction().begin();
			em.refresh(mas);
			em.getTransaction().commit();
	}

	
	public void deleteMasina(int masinaId) {
		Masina mas=em.find(Masina.class, masinaId);
		em.getTransaction().begin();
		em.remove(mas);
		em.getTransaction().commit();
	}

	
	public List<Masina> listaMasina() {
		List<Masina>sveMasina=em.createQuery("SELECT m FROM Masina m",Masina.class).getResultList();
		return sveMasina;
	}

	
	public Masina getMasina(int Id) {
		Masina mas=em.find(Masina.class, Id);
		return mas;
	}
	
	public Masina getMasinaLokacija(String lok)
	{
		List<Masina>masine=em.createQuery("SELECT o FROM Masina o",Masina.class).getResultList();
		for(int i=0;i<masine.size();i++)
		{
			if(masine.get(i).getLokacija()==lok)
				return masine.get(i);
		}
		return null;
	}
	
	
}
