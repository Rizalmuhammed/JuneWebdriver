package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class KpPageADD {

	WebDriver driver;
	
	@FindBy(xpath = "/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement addprop;

	
	@FindBy(name  = "proptype")
	WebElement sale;
	
	@FindBy(name =  "listtype")
	WebElement listing;
	
	@FindBy(name = "proplabel")
	WebElement label;
	
	@FindBy(name =  "propcategory")
    WebElement category;
	
	@FindBy(name =  "propcost")
	WebElement price;
	
	
	@FindBy(name =  "propbeds")
	WebElement bed;
	
	@FindBy(name =  "propbaths")
	WebElement bath;
	
	
	@FindBy(name =  "district")
	WebElement district;
	
	
	@FindBy(name =  "proplocation")
	WebElement location;
	
	
	
	@FindBy(name =  "propaddress")
	WebElement address;
	
	
	
	@FindBy(name =  "introlabel")
	WebElement summary;
	
	
	@FindBy(tagName = "a")
	List<WebElement> linksize;

	
	public KpPageADD(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	public void addpropclick() 
	{
		addprop.click();
		
	}
	
	
	public void sale(String value)
	{
		
		Select details=new Select (sale);
		details.selectByValue(value);
	}
	public void list(String list)
	{
		Select lists=new Select(listing);
		lists.selectByValue(list);
		}
	
	public void label(String labels)
	{
		label.sendKeys(labels);
		
	}
	
	public void caterory(String cat)
	{
		Select cats=new Select(category);
		cats.selectByValue(cat);
	}
	
	public void price(String proprice)
	{
		price.sendKeys(proprice);
	}
	
	public void bed(String beds )
	{
		bed.sendKeys(beds);
	}
	
	public void bath(String baths)
	{
		bath.sendKeys(baths);
	}
	
	public void district(String distrit)
	{
		Select dis=new Select(district);
		dis.selectByValue(distrit);
	}
	
	public void loc(String loca) throws Exception
	{
		Select loc=new Select(location);
		loc.selectByValue(loca);
		
	}
	
	public void address(String add)
	{
		address.sendKeys(add);
	}
	
	public void summary(String summ)
	{
		summary.sendKeys(summ);
	}
	
	public  String link()
	{
		return driver.getCurrentUrl();
	}
	public int linkcount() 
	{
		return linksize.size();
	}
}