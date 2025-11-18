package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingbackDataToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
	FileInputStream Fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\Book1.xlsx");	
	Workbook wb = WorkbookFactory.create(Fis);
	Sheet sh = wb.getSheet("campaign");
	Row row = sh.getRow(1);
	Cell cell = row.createCell(3);
	cell.setCellValue("Pass");
	FileOutputStream Fos = new FileOutputStream("C:\\Users\\DELL\\Desktop\\Book1.xlsx");
	wb.write(Fos);
	wb.close();
	
		
	}	
		
	}