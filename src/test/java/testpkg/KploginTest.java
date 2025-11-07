package testpkg;

import org.testng.annotations.Test;

import basepkg.Kpbase;
import pagepkg.KpLogin;


public class KploginTest extends Kpbase {

@Test
	public void Logintest() throws Exception
	{
	KpLogin login=new KpLogin(driver);
		login.setvalues("rizalmuhammed171@gmail.com", "rizal@1234");
		login.loginclick();
		Thread.sleep(2000);
	}
	}

