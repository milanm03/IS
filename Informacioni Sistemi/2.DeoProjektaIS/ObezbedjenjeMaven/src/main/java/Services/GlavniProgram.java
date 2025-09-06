package Services;



import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import Entities.Korisnik;
import Entities.Masina;
import Entities.Objekat;
import Entities.Provala;
import Entities.Server;
import Entities.Snimak;
import Entities.Zaposleni;

public class GlavniProgram {
private static EntityManager em;
	
	public static void main(String[] args)
	{
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("PotrckoPU");

		em = emf.createEntityManager();
		
		addKorisnik("Milan","Micovic","0616477801","milanmicovic03@gmail.com");
		addServer("WILDFLY","Visnjiceva");
		addMasina("lokacija",1);
		addObjekat("Orion","Leskovac","05143435",false,1);
		addSnimak(1,"2025-05-28 14:30:00","putanja",1,1);
		addProvala(1,"2025-05-28 14:30:00","Opis");
		addZaposleni("Nikola","Micoivc","teren","Nis",1);
		
		
		
		
	}
	  public static void addKorisnik(String ime, String prezime, String telefon, String email) {
	        Korisnik korisnik = new Korisnik(ime, prezime, telefon, email);
	        em.persist(korisnik);
	    }
	  public static void addMasina(String lokacija, int Id_servera) {
			Server ser=em.find(Server.class, Id_servera);
			Masina mas=new Masina(lokacija,ser);
			em.getTransaction().begin();
			em.persist(mas);
			em.getTransaction().commit();
		}
	  public static void addObjekat(String naziv, String adresa, String brojTelefona, boolean status,int masinaId) {
			Masina mas=em.find(Masina.class,masinaId);
			Objekat objekat=new Objekat(naziv,adresa,brojTelefona,status,mas);
			em.getTransaction().begin();
			em.persist(objekat);
			em.getTransaction().commit();	
			}
	  public static void addProvala(int ObjekatId, String vremeProvale, String opis) {
		    Objekat obj = em.find(Objekat.class, ObjekatId);
		    Provala provala = new Provala(obj, vremeProvale, opis);
		    obj.SetStatusObjekta(true);
		    em.getTransaction().begin();
		    em.persist(provala);
		    em.getTransaction().commit();
		}

	  public static void addServer(String naziv, String adresa) {
			Server ser=new Server(naziv,adresa);
			em.getTransaction().begin();
			em.persist(ser);
			em.getTransaction().commit();
		}
	  public static void addSnimak(int ObjId,String vremeProvale, String putanja, int idServer, int idMasina) {
			
			Objekat o=em.find(Objekat.class, ObjId);
			Masina m=em.find(Masina.class,idMasina);
			Server s=em.find(Server.class,idServer);
			Snimak snimak=new Snimak(ObjId,vremeProvale,putanja,o,false,s,m);
			em.getTransaction().begin();
			em.persist(snimak);
			em.getTransaction().commit();
		}
	  public static void addZaposleni(String ime, String prezime, String status, String lokacija,int objId) {
			Objekat obj=em.find(Objekat.class, objId);
			Zaposleni zap=new Zaposleni(obj,ime,prezime,status,lokacija);
			em.getTransaction().begin();
			em.persist(zap);
			em.getTransaction().commit();
		}
	

}
