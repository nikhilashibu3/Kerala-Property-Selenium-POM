package Testpkg;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.KPbaseClass;

public class KpHomeTest extends KPbaseClass{
	
	@Test
	public void homePageTest() throws Exception
	{
		wait.until(ExpectedConditions.urlContains("myhome"));
		boolean result= homePg.textVerify("My Properties");
		Assert.assertTrue(result,"text does not match ");
		homePg.linkClick();
		Thread.sleep(2000);
	}
	
	@Test
	public void titleVerification()
	{
		String actual=homePg.titleVerify();
		Assert.assertEquals(actual, "Real Estate Properties in Kerala - Buy, Sell, Rent | Kerala Property");
	}

	
}
