package javascriptexecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev");
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		Thread.sleep(2000);
		for(int i=0; i<=4; i++)
		{
			Thread.sleep(1000);
			jse.executeScript("window.scrollBy(0,200)");
		}
		for(int i=0; i<=4; i++)
		{
			Thread.sleep(1000);
			jse.executeScript("window.scrollBy(0,-200)");
		}

	}

}
