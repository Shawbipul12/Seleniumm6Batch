package mouseactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.gecko.driver","./software/geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement src = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement dst = driver.findElement(By.xpath("(//section[@class='w-[50%] flex flex-col gap-4 shadow-md rounded-md']/div)[1]"));
		act.dragAndDrop(src, dst).perform();
	}

}
