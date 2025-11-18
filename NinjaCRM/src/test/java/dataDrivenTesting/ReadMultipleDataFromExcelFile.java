package dataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		FileInputStream Fis = new FileInputStream("src\\test\\resources\\Book1.xlsx");
		Workbook wb = WorkbookFactory.create(Fis);
		Sheet sh = wb.getSheet("Sheet2");
		int rowcount = sh.getLastRowNum();
		for(int row=1;row<=rowcount;row++)
		{
			String alpha = sh.getRow(row).getCell(0).getStringCellValue();
			System.out.println(alpha);
		}

	}

}
