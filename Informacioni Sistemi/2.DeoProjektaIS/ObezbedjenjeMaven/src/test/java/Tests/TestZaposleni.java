package Tests;
import org.junit.After;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;


import Entities.Zaposleni;

import Services.ZaposleniServiceImpl;
import static org.junit.Assert.*;
public class TestZaposleni 
{
	private static ZaposleniServiceImpl service;
	@BeforeClass
	public static void initTest()
	{
		service=new ZaposleniServiceImpl();
		System.out.println("BeforeClass:Uspesno inicijalizovan test");
	}
	@Before
	public void testPreCondition()
	{
		Zaposleni z = service.getZaposleniImePrezime("Milan","Micovic");
		assertNull(z);
		System.out.println("Before:Preduslov");
	}
	@Test
	public void testAssertions()
	{
		service.addZaposleni("Milan", "Micovic", "teren","Ucitelja Josifa", 1);
		System.out.println("Test je izvrsen");
	}
	@After
	public void TestPostCondition()
	{
		Zaposleni z=service.getZaposleniImePrezime("Milan", "Micovic");
		assertNotNull(z);
		System.out.println("After:Post-Uslov");
	}
	@AfterClass
	public static void clearTest()
	{
		Zaposleni z=service.getZaposleniImePrezime("Milan", "Micovic");
		int id=z.GetZaposleniId();
		service.deleteZaposleni(id);
		System.out.println("AfterClass:Obrisani test podaci");
	}
}
