package Tests;

import org.junit.*;

import Entities.Provala;
import Services.ProvalaServiceImpl;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import static org.junit.Assert.*;

public class TestProvala {

    private static EntityManagerFactory emf;
    private static EntityManager em;
    private static ProvalaServiceImpl service;

    @BeforeClass
    public static void initTest() {
        emf = Persistence.createEntityManagerFactory("ObezbedjenjePU");
        em = emf.createEntityManager();

        service = new ProvalaServiceImpl();
        service.setEntityManager(em);

        System.out.println("BeforeClass: Inicijalizovan test");
    }

    @Before
    public void testPreCondition() {
        Provala p = service.GetProvalaImeObj("Orion");
        if (p != null) {
            service.removeProvala(p.GetIdProvale());
        }
        System.out.println("Before: Preduslov");
    }

    @Test
    public void testAssertions() {
        service.addProvala(1, null, null); // pretpostavlja se da objekat sa ID 1 već postoji u bazi
        System.out.println("Test je izvršen");
    }

    @After
    public void testPostCondition() {
        Provala p = service.GetProvalaImeObj("Orion");
        assertNotNull(p);
        System.out.println("After: Provala postoji");
    }

    @AfterClass
    public static void clearTest() {
        System.out.println("Početak clearTest");

        Provala p = service.GetProvalaImeObj("Orion");
        if (p == null) {
            System.out.println("Nema provale za Orion u AfterClass");
        } else {
            service.removeProvala(p.GetIdProvale()); // bez begin/commit ovde!
            System.out.println("Provala obrisana");
        }

        em.close();
        emf.close();
        System.out.println("AfterClass: Test završetak");
    }
}
