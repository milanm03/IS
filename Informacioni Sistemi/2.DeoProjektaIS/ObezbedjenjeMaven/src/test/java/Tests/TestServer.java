package Tests;
import org.junit.After;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;


import Entities.Server;

import Services.ServerServiceImpl;
import static org.junit.Assert.*;
public class TestServer 
{
	private static ServerServiceImpl service;
	@BeforeClass
	public static void initTest()
	{
		service=new ServerServiceImpl();
		System.out.println("BeforeClass:Uspesno inicijalizovan test");
	}
	@Before
	public void testPreCondition()
	{
		Server s=service.getServerNaziv("Server1");
		assertNull(s);
		System.out.println("Before:Preduslov");
	}
	@Test
	public void testAssertions()
	{
		service.addServer("Server1", "Adresa1");
		System.out.println("Test je izvrsen");
	}
	@After
	public void TestPostCondition()
	{
		Server s=service.getServerNaziv("Server1");
		assertNotNull(s);
		System.out.println("After:Post-Uslov");
	}
	@AfterClass
	public static void clearTest()
	{
		Server s=service.getServerNaziv("Server1");
		int id=s.getServerId();
		service.deleteServer(id);
		System.out.println("AfterClass:Obrisani test podaci");
	}
}
