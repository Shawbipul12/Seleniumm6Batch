package assertion;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class AssertionclassDemo {

	public static void main(String[] args) throws InterruptedException {
		String expectedResult="Facebook - log in or sign up";
		System.setProperty("webdriver.chrome.driver", "./software/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.facebook.com");
		String actualResult=driver.getTitle();
		System.out.println(actualResult);
		Thread.sleep(1000);

		Assert.assertEquals(actualResult, expectedResult);
		Thread.sleep(1000);
		driver.quit();

	}

}
