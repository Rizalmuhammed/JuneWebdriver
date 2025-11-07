package basepkg;

import java.lang.reflect.Method;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.internal.ReporterConfig;
import org.testng.internal.annotations.ITest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.KpLogin;
import pagepkg.KpPageADD;

public class Kpbase {

	
	public static ChromeDriver driver;
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	public KpPageADD log;
	public KpLogin login;


@BeforeTest
public void before ()
{
	reporter = new ExtentSparkReporter("./reports/myreport.html");
    reporter.config().setDocumentTitle("Automationreport");
    reporter.config().setReportName("functional test");
    reporter.config().setTheme(Theme.DARK);
    extent=new ExtentReports();
    extent.attachReporter(reporter);
    extent.setSystemInfo("hostname", "localhost");
    extent.setSystemInfo("os", "windows11");
    extent.setSystemInfo("Browser name", "chrome");
	driver=new ChromeDriver();
	driver.get("https://keralaproperty.in/member/login/");
	driver.manage().window().maximize();
}
@BeforeMethod
public void method(Method method)
{
	login=new KpLogin(driver);
	log=new KpPageADD(driver);
	test =extent.createTest(method.getName());
}
@AfterMethod
public void afthmtd(ITestResult result)
{
	if(result.getStatus()==ITestResult.FAILURE)
	{
		test.log(Status.FAIL, "test case failed is "+result.getName());
		test.log(Status.FAIL, "test case failed is "+result.getThrowable());

	}
}
}
