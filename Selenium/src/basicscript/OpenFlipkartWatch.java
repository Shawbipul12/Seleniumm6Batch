package basicscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OpenFlipkartWatch {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		FirefoxDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement link = driver.findElement(By.xpath("//input[@class='Pke_EE']"));
		link.sendKeys("Watch");
	    driver.findElement(By.xpath("//button[@class='_2iLD__']")).click();
	    driver.findElement(By.xpath("//a[text()='Wrist Watches']")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("//div[text()='Titan']")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("//div[text()='Strap Material']")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("//div[text()='Leather']")).click();
	    Thread.sleep(2000);
        driver.findElement(By.xpath("//a[@ title=\"Mechanical Automatic Analog Watch  - For Men 90195SL01\"]")).click();
	    
	}

}
