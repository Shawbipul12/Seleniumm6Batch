package ddt;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin {

	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream fis = new FileInputStream("./Files/Book1.xlsx");
		XSSFWorkbook book= new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("Sheet1");
		XSSFRow row = sheet.getRow(1);
		XSSFCell cell = row.getCell(0);
		String usn = cell.getStringCellValue(); 
		
		XSSFCell cell2=row.getCell(1);
		String pass = cell2.getStringCellValue();
		System.setProperty("webdriver.chrome.driver","./Software/chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement usn1=driver.findElement(By.cssSelector("input[placeholder='Email address or phone number']"));
		usn1.sendKeys(usn);
		Thread.sleep(2000);
		WebElement pwd=driver.findElement(By.cssSelector("input[placeholder='Password']"));
		pwd.sendKeys(pass);
		WebElement c=driver.findElement(By.cssSelector("button[type='submit']"));
		Thread.sleep(2000);
		c.click();
	}

}


