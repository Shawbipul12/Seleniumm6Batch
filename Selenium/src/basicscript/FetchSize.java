package basicscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FetchSize {

	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		FirefoxDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/Folder%20containing%20virus/dummmy.html");
		WebElement ele = driver.findElement(By.tagName("input"));
		System.out.println(ele.isDisplayed());
		System.out.println(ele.isEnabled());
		

	}

}
