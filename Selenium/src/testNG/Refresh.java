package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Refresh {

	public static void main(String[] args) throws InterruptedException 
	{
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement usn=driver.findElement(By.cssSelector("input[name='email']"));
		usn.sendKeys("Bipul");
		Thread.sleep(1000);
		WebElement pswd=driver.findElement(By.cssSelector("input[type='password']"));
		pswd.sendKeys("56454");
		Thread.sleep(1000);
		driver.navigate().refresh();
		WebElement us=driver.findElement(By.cssSelector("input[name='email']"));
		us.sendKeys("Bipul");
		Thread.sleep(1000);
		WebElement psw=driver.findElement(By.cssSelector("input[type='password']"));
		psw.sendKeys("56454");
		
		
	}

}
