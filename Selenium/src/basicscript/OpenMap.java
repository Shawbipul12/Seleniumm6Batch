package basicscript;

import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.chrome.ChromeDriver;

public class OpenMap {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
//		WebDriver driver = new ChromeDriver();
		FirefoxDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/maps/@22.4506121,88.3734908,14z?entry=ttu&g_ep=EgoyMDI1MDYzMC4wIKXMDSoASAFQAw%3D%3D");
		Thread.sleep(1000);
		WebElement directionsBtn = driver.findElement(By.className("hArJGc"));
		directionsBtn.click();
		Thread.sleep(1000);
		WebElement source = driver.findElement(By.cssSelector("input[aria-label='Choose starting point, or click on the map...']"));
		source.sendKeys("Gargi Memorial Institute of Technology");
		Thread.sleep(2000);
		WebElement destination = driver.findElement(By.cssSelector("input[aria-label='Choose destination, or click on the map...']"));
		destination.sendKeys("pune");
		driver.findElement(By.cssSelector("button[aria-label='Reverse starting point and destination']")).click();
//		Thread.sleep(3000);
//		driver.quit();
		
	}

}
