package basicscript;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webele {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		WebElement ele = driver.findElement(By.xpath("//img[@alt='Mobiles & Tablets']"));
		Point loc = ele.getLocation();
		int x=loc.getX();
		int y=loc.getY();
		System.out.println(x+" x-axis "+y+" y-axis");
		ele.getSize();
		ele.getRect();
		driver.quit();
	}

}
