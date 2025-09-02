package assertion;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class NotEquals {

	public static void main(String[] args) {
		String ER="Facsebook";
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		Assert.assertNotEquals(driver.getTitle(), ER);
		driver.close();
	}

}
