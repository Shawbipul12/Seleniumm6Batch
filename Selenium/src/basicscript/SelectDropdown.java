package basicscript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/Folder%20containing%20virus/Dropdown.html");
		WebElement dd= driver.findElement(By.id("Fruits"));
		Select ss = new Select(dd);
		ss.selectByIndex(0);
		Thread.sleep(1000);
		ss.selectByValue("2");
		Thread.sleep(1000);
		ss.selectByVisibleText("Mango");
		Thread.sleep(1000);
		System.out.println(ss.getFirstSelectedOption().getText());
		System.out.println("-------------------------------------------------");
		
		List<WebElement> l1 = ss.getAllSelectedOptions();
		for(WebElement wb: l1)
		{
			System.out.println(wb.getText());
		}
		
		driver.quit();
	}

}
