package Advance;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {

	public static void main(String[] args) throws Throwable {

//		FileInputStream fis = new FileInputStream("./src/test/resources/Data/TestScriptData.xlsx");
//		Workbook book = WorkbookFactory.create(fis);
//		Sheet sheet = book.getSheet("Sheet 1");
//		Row row = sheet.getRow(1);
//		Cell cell = row.getCell(2);
//		String value = cell.getStringCellValue();
//		book.close();
		FileInputStream fis2 = new FileInputStream("./src/test/resources/Data/TestScriptData.xlsx");
		Workbook book = WorkbookFactory.create(fis2);
		String value = book.getSheet("Sheet 1").getRow(3).getCell(2).getStringCellValue();
		book.close();
		System.out.println(value);
	}

}
