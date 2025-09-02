package basicscript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DemoQspiderFreez {

	public static void main(String args[]) throws InterruptedException {

		String key= "webdriver.gecko.driver";
		String value="./software/geckodriver.exe";
		System.setProperty(key, value);
	    WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
        driver.get("https://www.google.com/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class='XPuBac']//promo-button-text[1]")).click();     
        driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("Selenium");
        Thread.sleep(2000);
        List<WebElement> eles = driver.findElements(By.xpath("//div[@class='wM6W7d']"));
        for(WebElement ele:eles) {
        	System.out.println(ele.getText());       	
        	if("selenium 30".equals(ele.getText())) {
        		ele.click();
        		return;
        	}
        	
        }
        
}
}