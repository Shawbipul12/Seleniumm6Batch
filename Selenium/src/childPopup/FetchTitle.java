package childPopup;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FetchTitle {

	public static void main(String[] args) throws InterruptedException, AWTException {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/downloads/");
		Thread.sleep(2000);
		List<WebElement> eles = driver.findElements(By.xpath("//a[text()='API Docs']"));
		Actions act =new Actions(driver);
		Robot r= new Robot();
		for(WebElement ele:eles) {
			act.contextClick(ele).perform();
			Thread.sleep(100);
			r.keyPress(KeyEvent.VK_PAGE_DOWN);
			r.keyRelease(KeyEvent.VK_PAGE_DOWN);
			Thread.sleep(100);
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(100);
			
			
		}
		Set<String> wins = driver.getWindowHandles();
		
		String parent = driver.getWindowHandle();
		wins.remove(parent);
		for(String child:wins) {
			driver.switchTo().window(child);
			
			System.out.println(driver.getTitle());
			driver.close();
			
		}
	}

}
