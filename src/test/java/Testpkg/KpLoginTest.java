package Testpkg;
import org.testng.annotations.Test;
import Basepkg.KPbaseClass;

public class KpLoginTest extends KPbaseClass{
	
	@Test
	public void loginTest() throws Exception
	{
		kpPage.setValues("nikhi@gmail.com", "123456");
		kpPage.loginClick();
		
		
	}

}
