package popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FreezAnyDate {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[@class='lbl_input appendBottom10'])[3]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@aria-label='Fri Aug 22 2025']")).click();

	}

}
