package javascriptexecutor;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class AmazonScroll {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,4500)");
		Thread.sleep(1000);
		WebElement ele = driver.findElement(By.xpath("//span[@class='a-button a-spacing-mini a-spacing-top-mini a-button-span2 a-button-primary']"));
		if(ele.isDisplayed())
		{
			File temp = ele.getScreenshotAs(OutputType.FILE);
			File perm = new File("./Defect/"+"D1.png");
			FileHandler.copy(temp, perm);
		}
		Thread.sleep(1000);
		
		driver.quit();
		
		
		

	}

}
