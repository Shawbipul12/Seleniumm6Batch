package basicscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdLocator {

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/Dummy.html");
		WebElement link = driver.findElement(By.tagName("a"));
		link.click();	
	    WebElement usn=driver.findElement(By.id("email"));
		usn.sendKeys("Admin");
		WebElement ps=driver.findElement(By.id("pass"));
		ps.sendKeys("bipul");
//		driver.findElement(By.name("login")).click();
		WebElement Login = driver.findElement(By.name("login"));
		Login.click();
	
	}

}
