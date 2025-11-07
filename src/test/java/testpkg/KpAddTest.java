package testpkg;


import org.testng.annotations.Test;

import basepkg.Kpbase;

public class KpAddTest extends Kpbase
{
@Test(priority = 1)
public void addpro() throws Exception 
{
	Thread.sleep(2000);
	log.addpropclick();
}

	@Test(priority = 1)
	public void sale()
	{
		log.sale("rent");
	}
	
	
	@Test(priority = 2)
	public void list()
	{
		log.list("featured");
	}
	@Test(priority = 3)
	public void label()
	{
		log.label("5 Acre plot");
	}
	@Test(priority = 4)
	public void cate()
	{
		log.caterory("7");
	}
	@Test(priority =5 )
	public void price()
	{
		log.price("5000000");
	}
	
	@Test(priority = 6)
	public void bed()
	{
		log.bed("5");
	}
	@Test(priority = 7)
	public void bath()
	{
		log.bath("2");
	}
	@Test(priority = 8)
	public void diss()
	{
		log.district("8");
	}
	@Test(priority = 9)
	public void loca() throws Exception
	{
		Thread.sleep(2000);
		log.loc("33");
	}
	@Test(priority = 10)
	public void address()
	{
		log.address("Kochi,Kakkanad");
	}
	
	@Test(priority = 11)
	public void summary()
	{
		log.summary("Alan's House for Sale");
	}
	
	@Test(priority = 12)
	public void linktest()
	{
//		log.linkcount();
		System.out.println("link size:  "+log.linkcount());
	}
}

