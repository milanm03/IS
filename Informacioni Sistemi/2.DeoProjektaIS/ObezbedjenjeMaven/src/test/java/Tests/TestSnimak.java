package Tests;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import Entities.Snimak;
import Services.SnimakServiceImpl;

import static org.junit.Assert.*;

import java.util.List;

public class TestSnimak {
    private static SnimakServiceImpl service;
    private static int testSnimakId; // ID koji ćemo zapamtiti

    @BeforeClass
    public static void initTest() {
        service = new SnimakServiceImpl();
        System.out.println("BeforeClass: Uspesno inicijalizovan test");
    }

    @Before
    public void testPreCondition() {
        List<Snimak> snimci = service.GetSnimakObjNaziv("Orion");
        // Može biti prazna ili ne, ali proveravamo da test ne pokreće više puta isti podatak
        System.out.println("Before: Broj snimaka pre testa = " + snimci.size());
    }

    @Test
    public void testAssertions() {
        service.addSnimak(1, "25.06.2025 15:30", "putanja1", 1, 3);
        List<Snimak> snimci = service.GetSnimakObjNaziv("Orion");

        // Nađi onaj sa putanjom koju znamo da smo ubacili
        for (Snimak s : snimci) {
            if ("putanja1".equals(s.GetPutanjaDoSnimka())) {
                testSnimakId = s.GetSnimakId();
                break;
            }
        }

        service.posaljiSnimkeNaServer(snimci);
        service.cuvajSnimkeNaMasini(snimci);
        System.out.println("Test je izvrsen");
    }

    @After
    public void TestPostCondition() {
        Snimak s = service.GetSnimak(testSnimakId);
        assertNotNull(s);
        System.out.println("After: Post-Uslov - Snimak postoji sa ID: " + testSnimakId);
    }

    @AfterClass
    public static void clearTest() {
        if (testSnimakId != 0) {
            service.deleteSnimak(testSnimakId);
            System.out.println("AfterClass: Obrisan test snimak sa ID: " + testSnimakId);
        } else {
            System.out.println("AfterClass: Nema snimka za brisanje.");
        }
    }
}
