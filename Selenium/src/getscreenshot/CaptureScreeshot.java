package getscreenshot;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CaptureScreeshot {

	public static void main(String[] args) throws IOException {
		Date d = new Date();
		String newd = d.toString().replace(":", "_");
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement ele = driver.findElement(By.name("q"));
		File temp = ele.getScreenshotAs(OutputType.FILE);
		File perm = new File("./Defect/"+newd+"D1.png");
		FileHandler.copy(temp, perm);

	}

}
