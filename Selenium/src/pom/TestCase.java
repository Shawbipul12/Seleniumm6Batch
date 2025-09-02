package pom;

import org.testng.annotations.Test;

public class TestCase extends GenericLaunchBro{
	@Test
	public void LoginFacebook()
	{
		LoginPage lp = new LoginPage(driver);
		lp.enterUsn();
		lp.enterPsw();
		lp.clickLogin();
	}
}
