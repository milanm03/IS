package Tests;
import org.junit.After;


import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Entities.Masina;
import Services.MasinaServiceImpl;

import static org.junit.Assert.*;
public class TestMasina 
{
	private static MasinaServiceImpl service;
	@BeforeClass
	public static void initTest()
	{
		service=new MasinaServiceImpl();
		System.out.println("BeforeClass:Uspesno inicijalizovan test");
	}
	@Before
	public void testPreCondition()
	{
		Masina m=service.getMasinaLokacija("Mlinska");
		assertNull(m);
		System.out.println("Before:Preduslov");
	}
	@Test
	public void testAssertions()
	{
		service.addMasina("Mlinska", 1);
		System.out.println("Test je izvrsen");
	}
	@After
	public void TestPostCondition()
	{
		Masina m=service.getMasinaLokacija("Mlinska");
		assertNotNull(m);
		System.out.println("After:Post-Uslov");
	}
	@AfterClass
	public static void clearTest()
	{
		Masina m=service.getMasinaLokacija("Mlinska");
		int id=m.getMasinaId();
		service.deleteMasina(id);
		System.out.println("AfterClass:Obrisani test podaci");
	}
}
