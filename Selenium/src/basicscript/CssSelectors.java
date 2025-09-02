package basicscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class CssSelectors {
	public static void main(String[] args)  {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement usn=driver.findElement(By.cssSelector("input[name='email']"));
		usn.sendKeys("Bipul");
		WebElement pswd=driver.findElement(By.cssSelector("input[type='password']"));
		pswd.sendKeys("56454");
		driver.findElement(By.cssSelector("button[type='submit']")).click();  
//		driver.quit();
		
		
		
	}
}