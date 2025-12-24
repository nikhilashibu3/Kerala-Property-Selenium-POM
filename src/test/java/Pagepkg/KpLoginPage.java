package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KpLoginPage {

	WebDriver driver;
	
	@FindBy(id="ulogin")
	WebElement usernameField;
	
	@FindBy(id="upass")
	WebElement passwordField;
	
	@FindBy(id="sub_logbtn")
	WebElement loginBtn;
	
	
	public KpLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//action methods
	public void setValues(String username, String password)
	{
		usernameField.sendKeys(username);
		passwordField.sendKeys(password);
	}
	
	public void loginClick() throws Exception
	{
		loginBtn.click();
		Thread.sleep(2000);
	}
	
}
