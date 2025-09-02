package basicscript;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.firefox.FirefoxDriver;

public class NavigateMethod {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		FirefoxDriver driver = new FirefoxDriver();
		driver.navigate().to("https://www.flipkart.com/");
//		Thread.sleep(1000);
//		driver.navigate().to("https://www.youtube.com/");
//		Thread.sleep(1000);
//		driver.navigate().back();
//		Thread.sleep(1000);
//		driver.navigate().forward();
		Dimension d = new Dimension(300,400);
		driver.manage().window().setSize(d);
		Point p = new Point(300,400);
		driver.manage().window().setPosition(p);

	}

}
