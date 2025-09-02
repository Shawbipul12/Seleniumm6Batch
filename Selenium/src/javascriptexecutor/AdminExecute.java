package javascriptexecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AdminExecute {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		FirefoxDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/Disabledele.html");
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		Thread.sleep(2000);
//		jse.executeScript("document.getElementById('i1').value='Admin' ");
		System.out.println("---------------------------------------------");
		jse.executeScript("document.getElementById('i1').value=''");

	}

}
