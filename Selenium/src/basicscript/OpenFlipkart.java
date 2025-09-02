package basicscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OpenFlipkart {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		FirefoxDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(1000);	
		WebElement link = driver.findElement(By.xpath("//input[@class='Pke_EE']"));
		link.sendKeys("Mobile");
		driver.findElement(By.xpath("//button[@class='_2iLD__']")).click();  
		driver.findElement(By.xpath("//div=[@]")).click();
	}

}
