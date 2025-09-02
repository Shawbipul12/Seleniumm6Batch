package basicscript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class EnterTheUrl {

	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		List<WebElement> eles = driver.findElements(By.xpath("//img"));
		int count = eles.size();
		for(int i = 0; i<count; i++)
		{
			WebElement ele = eles.get(i);
			System.out.println(ele.getText()+"  "+(i+1));
		}
		driver.quit();

	}

}
