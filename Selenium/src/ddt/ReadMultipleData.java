package ddt;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadMultipleData {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./Files/Book1.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("Flipkart Links");
		int lastRow = sheet.getLastRowNum();//409
		for(int i=0; i<lastRow; i++)//408<409
		{
			XSSFRow row = sheet.getRow(i);
			XSSFCell cell = row.getCell(0);
			String value = cell.getStringCellValue();
			System.out.println(value);
		}
		book.close();
		fis.close();
	}

}
