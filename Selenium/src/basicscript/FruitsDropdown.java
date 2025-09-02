package basicscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FruitsDropdown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/Folder%20containing%20virus/Dropdown.html");
		WebElement dd = driver.findElement(By.id("fruits"));
		Select s = new Select(dd);
		s.selectByIndex(0);
		Thread.sleep(2000);
		s.selectByValue("1");
		Thread.sleep(2000);
		s.selectByVisibleText("2");
		Thread.sleep(2000);
		s.deselectAll();
		driver.quit();
	

	}

}
