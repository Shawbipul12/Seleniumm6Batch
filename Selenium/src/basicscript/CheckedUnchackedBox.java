package basicscript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CheckedUnchackedBox {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/Folder%20containing%20virus/Checkbox.html");
		List<WebElement> eles  = driver.findElements(By.xpath("//input"));
		for(int i=0; i<eles.size(); i++)
		{
			WebElement ele = eles.get(i);
//			Thread.sleep(500);
			ele.click();
		}
		for(int j=eles.size()-1; j>=0; j--)
		{
			WebElement ele = eles.get(j);
//			Thread.sleep(500);
			ele.click();
		}
		
		

	}

}
