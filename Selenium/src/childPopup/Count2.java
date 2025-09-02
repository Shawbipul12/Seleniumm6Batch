package childPopup;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Count2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser/newTab?sublist=1");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='view more'])[1]")).click();
		Thread.sleep(1000);
		Set<String> wins = driver.getWindowHandles();
		String parent = driver.getWindowHandle();
		wins.remove(parent);
		for(String win : wins)
		{
			driver.switchTo().window(win);
			Thread.sleep(2000);
			driver.close();
		}
	}

}
