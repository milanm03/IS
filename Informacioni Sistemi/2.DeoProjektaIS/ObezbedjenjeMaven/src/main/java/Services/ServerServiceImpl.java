package Services;

import java.util.List;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import Entities.Server;
@Remote(ServerService.class)
@Stateless
public class ServerServiceImpl implements ServerService {
private EntityManager em;
	
	public ServerServiceImpl()
	{
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("ObezbedjenjePU");
		this.em=emf.createEntityManager();
	}

	
	public void addServer(String naziv, String adresa) {
		Server ser=new Server(naziv,adresa);
		em.getTransaction().begin();
		em.persist(ser);
		em.getTransaction().commit();
	}

	
	public void updateServer(int ServerId, String naziv, String adresa) {
		Server ser=em.find(Server.class,ServerId);
		ser.setAdresaServera(adresa);
		ser.SetNaziv(naziv);
		em.getTransaction().begin();
		em.refresh(ser);
		em.getTransaction().commit();
	}

	
	public void deleteServer(int ServerId) {
		Server ser=em.find(Server.class, ServerId);
		em.getTransaction().begin();
		em.remove(ser);
		em.getTransaction().commit();
	}
	public Server getServer(int Id) {
		Server ser=em.find(Server.class, Id);
		return ser;
	}


	@Override
	public Server getServerNaziv(String naziv) {
		List<Server>serveri=em.createQuery("SELECT s FROM Server s",Server.class).getResultList();
		for(int i=0;i<serveri.size();i++)
		{
			if(serveri.get(i).getNaziv()==naziv)
				return serveri.get(i);
		}
		return null;
	}
	
}
