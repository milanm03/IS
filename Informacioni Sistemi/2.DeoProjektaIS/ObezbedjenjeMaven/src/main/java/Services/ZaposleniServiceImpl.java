package Services;

import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import Entities.Objekat;
import Entities.Zaposleni;
@Remote(ZaposleniService.class)
@Stateless
public class ZaposleniServiceImpl implements ZaposleniService {
	private EntityManager em;
	public ZaposleniServiceImpl()
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("ObezbedjenjePU");
		this.em=emf.createEntityManager();
	}
	
	public void addZaposleni(String ime, String prezime, String status, String lokacija,int objId) {
		Objekat obj=em.find(Objekat.class, objId);
		Zaposleni zap=new Zaposleni(obj,ime,prezime,status,lokacija);
		em.getTransaction().begin();
		em.persist(zap);
		em.getTransaction().commit();
	}
	
	public void updateZaposleni(int IdZaposlenog, String ime, String prezime, String status, String lokcaija,int objId) {
		Objekat obj=em.find(Objekat.class, objId);
		Zaposleni zap=em.find(Zaposleni.class, IdZaposlenog);
		zap.SetIme(ime);
		zap.SetPrezime(prezime);
		zap.SetStatus(status);
		zap.SetLokacija(lokcaija);
		zap.setObjekat(obj);
		em.getTransaction().begin();
		em.refresh(zap);
		em.getTransaction().commit();
	}
	
	public void deleteZaposleni(int IdZaposlenog) {
		Zaposleni zap=em.find(Zaposleni.class,IdZaposlenog);
		em.getTransaction().begin();
		em.remove(zap);
		em.getTransaction().commit();
	}
	
	public List<Zaposleni> listaZaposlenih() {
		List<Zaposleni>sviZaposleni=em.createQuery("SELECT z FROM Zaposleni z",Zaposleni.class).getResultList();
		return sviZaposleni;
	}
	
	public Zaposleni getZaposleni(int Id) {
		Zaposleni z=em.find(Zaposleni.class, Id);
		return z;
		
	}

	
	public void ObavestiZaposlene(int objekatId) 
	{
		Objekat obj=em.find(Objekat.class, objekatId);
		for(Zaposleni zap : obj.getZaposleni())
		{
			if(zap.getStatus()=="teren" && obj.getStatusObjekta()==true)
			{
				System.out.println("Zaposlen : "+zap.getIme()+zap.getPrezime()+"je uspesno obavesten o provali");
			}
		}
		System.out.println("Zaposleni koji su na terenu su obavesteni");
	}

	@Override
	public Zaposleni getZaposleniImePrezime(String Ime, String Prezime) {

		List<Zaposleni>sviZaposleni=em.createQuery("SELECT k FROM Zaposleni k",Zaposleni.class).getResultList();
		
		for(int i=0;i<sviZaposleni.size();i++)
		{
			if(sviZaposleni.get(i).getIme()==Ime && sviZaposleni.get(i).getPrezime()==Prezime)
				return sviZaposleni.get(i);
		}
		return null;
	}
}
