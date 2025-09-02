package ddt;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CreateNewSheet {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./Files/Book1.xlsx");
		XSSFWorkbook book= new XSSFWorkbook(fis);
		XSSFSheet sheet = book.createSheet("Sheet2");
		XSSFRow row = sheet.createRow(0);
		XSSFCell cell = row.createCell(0);
		cell.setCellValue("Black Dog with 15k followers");
		FileOutputStream fos = new FileOutputStream("./Files/Book1.xlsx");
		book.write(fos);

	}

}
