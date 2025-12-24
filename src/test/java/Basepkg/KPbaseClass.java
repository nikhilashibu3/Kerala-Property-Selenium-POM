package Basepkg;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import Pagepkg.AddPropertyPage;
import Pagepkg.KpHomePage;
import Pagepkg.KpLoginPage;

public class KPbaseClass {
	
	public static WebDriver driver;
	public static KpLoginPage kpPage;
	public static KpHomePage homePg;
	public static AddPropertyPage addPropertypg;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;
	
	
	@BeforeTest
	public void setup()
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications");
	    driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@BeforeMethod
	public void beforeMethod()
	{
		 wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		 kpPage=new KpLoginPage(driver);
		 homePg=new KpHomePage(driver);
		 addPropertypg=new AddPropertyPage(driver);
		 js = (JavascriptExecutor) driver;
		 
	}
}
