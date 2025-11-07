package pagepkg;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class KpLogin {
	ChromeDriver driver;

	@FindBy(xpath = "//*[@id=\"ulogin\"]")
	WebElement usrname;
	
	@FindBy(xpath = "//*[@id=\"upass\"]")
	WebElement pass;
	
    @FindBy(xpath = "//*[@id=\"sub_logbtn\"]")
    WebElement loginbtn;
    
    public KpLogin(ChromeDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void setvalues(String email,String pswd)
	{
		usrname.sendKeys(email);
		pass.sendKeys(pswd);
	}
	public void loginclick()
	{
		loginbtn.click();
}

}
