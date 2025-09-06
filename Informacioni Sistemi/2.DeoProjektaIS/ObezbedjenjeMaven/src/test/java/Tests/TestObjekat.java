package Tests;

import org.junit.After;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Entities.Objekat;
import Services.ObjekatServiceImpl;
import static org.junit.Assert.*;

public class TestObjekat 
{
	private static ObjekatServiceImpl service;
	@BeforeClass
	public static void initTest()
	{
		service=new ObjekatServiceImpl();
		System.out.println("BeforeClass:Uspesno inicijalizovan test");
	}
	@Before
	public void testPreCondition()
	{
		Objekat o=service.GetObjekatIme("MAXI");
		assertNull(o);
		System.out.println("Before:Preduslov");	
	}
	@Test
	public void testAssertions()
	{
		service.addObjekat("Orion","Ul Mose Pijade 23","0626477901",false,1);
		System.out.println("Test je izvrsen");
	}
	@After
	public void testPostCondition()
	{
		Objekat o=service.GetObjekatIme("Orion");
		assertNotNull(o);
		System.out.println("After:Post-Uslov");
	}
	@AfterClass
	public static void clearTest()
	{
		Objekat o=service.GetObjekatIme("Orion");
		int id=o.getIdObjekat();
		service.deleteObjekat(id);
		System.out.println("AfterClass:Obrisani test podaci");
	}
	
}

