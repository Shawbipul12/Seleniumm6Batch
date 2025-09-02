package popups;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopup {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebElement FileUp = driver.findElement(By.id("resume"));
		Thread.sleep(1000);
		FileUp.sendKeys("C:/Users/User/OneDrive/Desktop/Bikram Kumar Presentation.pptx");

	}

}
