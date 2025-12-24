package Pagepkg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KpHomePage {

	WebDriver driver;
	
	@FindBy(xpath="//h2[contains(text(),\"My Properties\")]")
	WebElement titleHomePg;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement addPropertyLink;
	
	public KpHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//action method
	public String titleVerify()
	{
		return driver.getTitle();
	}
	
	public boolean textVerify(String expTitle)
	{
		String actualTitle = titleHomePg.getText();
        return actualTitle.equals(expTitle);
	}
	
	public void linkClick()
	{
		addPropertyLink.click();
	}
}
