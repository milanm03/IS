package Tests;

import org.junit.*;

import Entities.Korisnik;
import Services.KorisnikServiceImpl;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import static org.junit.Assert.*;

public class TestKorisnik {

    private static EntityManagerFactory emf;
    private static EntityManager em;
    private static KorisnikServiceImpl service;

    @BeforeClass
    public static void initTest() {
        emf = Persistence.createEntityManagerFactory("ObezbedjenjePU");
        em = emf.createEntityManager();

        service = new KorisnikServiceImpl();
        service.setEntityManager(em);
    }

    @Before
    public void clearBefore() {
        Korisnik k = service.GetKorisnikImePrezime("Petar", "Petrovic");
        if (k != null) {
            em.getTransaction().begin();
            service.deleteKorisnik(k.getIdKorisnika());
            em.getTransaction().commit();
        }
    }
    @Test
    public void testDodavanjeKorisnika() {
        em.getTransaction().begin();
        service.addKorisnik("Petar", "Petrovic", "0616477801", "petarpetrovic03@gmail.com");
        em.getTransaction().commit();

        Korisnik k = service.GetKorisnikImePrezime("Petar", "Petrovic");
        assertNotNull("Korisnik nije dodat", k);
        assertEquals("Ime nije ispravno", "Petar", k.getIme());
        assertEquals("Prezime nije ispravno", "Petrovic", k.getPrezime());
        System.out.println("Test uspešno prošao");
    }
    @AfterClass
    public static void clearAfter() {
        Korisnik k = service.GetKorisnikImePrezime("Petar", "Petrovic");
        if (k != null) {
            em.getTransaction().begin();
            service.deleteKorisnik(k.getIdKorisnika());
            em.getTransaction().commit();
            System.out.println("Test korisnik obrisan");
        }
        em.close();
        emf.close();
    }
}
