package Pagepkg;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddPropertyPage {

	WebDriver driver;
	JavascriptExecutor js;
	WebDriverWait wait;
	
	@FindBy(id="proptype")
	WebElement propertyForField;
	
	@FindBy(id="listtype")
	WebElement listingPlanField;
	
	@FindBy(id="proplabel")
	WebElement propertyLabelInpt;
	
	@FindBy(id="propcategory")
	WebElement categoryField;
	
	@FindBy(id="propcost")
	WebElement expPriceField;
	
	@FindBy(id="propbeds")
	WebElement bedCount;
	
	@FindBy(id="propbaths")
	WebElement bathCount;
	
	@FindBy(id="district")
	WebElement districtField;
	
	@FindBy(id="proplocation")
	WebElement locationField;

	@FindBy(id="propaddress")
	WebElement addressField;
	
	@FindBy(id="introlabel")
	WebElement titleField;
	
	@FindBy(xpath = "//iframe[contains(@class,'wysihtml5-sandbox')]")
	WebElement summaryField;
	
	 @FindBy(xpath = "/html/body")     // Element *inside* iframe
	    WebElement summaryBody;
	
	@FindBy(id="userfile")
	WebElement fileUploadBtn;
	
	@FindBy(id="sub_frmproperty")
	WebElement submitBtn;
	
	public AddPropertyPage(WebDriver driver) {
		this.driver=driver;
		this.js = (JavascriptExecutor) driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	
	
	//action methods
	
	public void listingPreference(String propertfor, String listingPlan)
	{
		Select propFor=new Select(propertyForField);
		propFor.selectByVisibleText(propertfor);
		
		Select listPlan=new Select(listingPlanField);
		listPlan.selectByVisibleText(listingPlan);
	}
	
	public void propertyinfo(String proplabel,String categoryVal,String expCost, String bedNo,String bathNo, String districtVal,
			String locationVal, String adressval, String titleVal) throws Exception
	{
		propertyLabelInpt.sendKeys(proplabel);
		
		Select category=new Select(categoryField);
		category.selectByVisibleText(categoryVal);
		
		expPriceField.sendKeys(expCost);
		bedCount.sendKeys(bedNo);
		bathCount.sendKeys(bathNo);
		
		Select district=new Select(districtField);
		district.selectByVisibleText(districtVal);
		Thread.sleep(2000);
		
		js.executeScript("arguments[0].scrollIntoView(true);", locationField);
		wait.until(ExpectedConditions.elementToBeClickable(locationField));
		Select location=new Select(locationField);
		location.selectByVisibleText(locationVal);
		
		addressField.sendKeys(adressval);
		titleField.sendKeys(titleVal);
	}

	
	public void uploadFile(String path) {
		fileUploadBtn.sendKeys(path);
	}
	
	   public void switchToFormIframe(String text) {
	        driver.switchTo().frame(summaryField);
	        summaryBody.clear();
	        summaryBody.sendKeys(text);
	        driver.switchTo().defaultContent();
	    }
	   
	   public void submitClick()
	   {
		   submitBtn.click(); 
	   }
	
	
}
