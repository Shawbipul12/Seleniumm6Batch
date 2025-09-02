package javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InstagramLogin {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./software/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		WebElement usn = driver.findElement(By.xpath("(//input[@class='_aa4b _add6 _ac4d _ap35'])[1]"));
		usn.sendKeys("shawbipul2002@gmail.com");
		Thread.sleep(1000);
		WebElement pwd = driver.findElement(By.xpath("//input[@aria-label='Password']"));
		pwd.sendKeys("Gopal@12345");
		Thread.sleep(1000);
		WebElement log = driver.findElement(By.xpath("(//div[@class='html-div xexx8yu xyri2b x18d9i69 x1c1uobl x9f619 xjbqb8w x78zum5 x15mokao x1ga7v0g x16uus16 xbiv7yw x1xmf6yo x1e56ztr x11hdunq x11gldyt x1n2onr6 x1plvlek xryxfnj x1c4vz4f x2lah0s xdt5ytf xqjyukv x1qjc9v5 x1oa3qoh x1nhvcw1'])[1]"));
		log.click();
		Thread.sleep(8000);
		WebElement search = driver.findElement(By.xpath("//span[@aria-describedby=\"_r_3_\"]"));
		Thread.sleep(2000);
		search.click();
		driver.findElement(By.xpath("//input[@placeholder=\"Search\"]")).sendKeys("Narendra Modi");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//div[@class=\"x9f619 x1n2onr6 x1ja2u2z x78zum5 xdt5ytf x2lah0s x193iq5w xeuugli x1iyjqo2\"])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//div[.='Follow'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class=\"html-div xdj266r x14z9mp xat24cr x1lziwak xexx8yu xyri2b x18d9i69 x1c1uobl x9f619 xjbqb8w x78zum5 x15mokao x1ga7v0g x16uus16 xbiv7yw x1n2onr6 x1plvlek xryxfnj x1c4vz4f x2lah0s xdt5ytf xqjyukv x1qjc9v5 x1oa3qoh x1nhvcw1\"])[9]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//div[@class=\"html-div xdj266r x14z9mp xat24cr x1lziwak x9f619 xjbqb8w x78zum5 x15mokao x1ga7v0g x16uus16 xbiv7yw xv54qhq xf7dkkf x1l90r2v xyamay9 x1uhb9sk x1plvlek xryxfnj x1c4vz4f x2lah0s xdt5ytf xqjyukv x1qjc9v5 x1oa3qoh x1nhvcw1\"])[8]")).click();
		Thread.sleep(1000);
		driver.quit();

	}

}
