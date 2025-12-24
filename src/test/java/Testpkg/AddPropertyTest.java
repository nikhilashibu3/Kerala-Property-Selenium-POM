package Testpkg;

import org.testng.annotations.Test;

import Basepkg.KPbaseClass;

public class AddPropertyTest extends KPbaseClass{

	@Test
	public void addPropertyFormValidation() throws Exception
	{
		addPropertypg.listingPreference("Rental", "Featured Listing");
		addPropertypg.propertyinfo(
				"Test Property", 
				"House", 
				"20000", 
				"4", 
				"2", 
				"Thiruvananthapuram", 
				"Alumkuzhy", 
				"test addrss", 
				"test title");

		addPropertypg.switchToFormIframe("summmary for plot sale");
		addPropertypg.uploadFile("C:\\Users\\91790\\OneDrive\\Desktop\\Nikhila_Shibu_CV.pdf");
		addPropertypg.submitClick();
		
	}
}
