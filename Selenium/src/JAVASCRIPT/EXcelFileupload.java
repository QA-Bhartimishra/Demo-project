package JAVASCRIPT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class EXcelFileupload {

	public static void main(String[] args) throws EncryptedDocumentException, IOException  {
		//file path
		FileInputStream fis = new FileInputStream("C:\\Users\\Recon\\Documents\\Mfine-Pipeline.xlsx");
		//xcel file open
		   //excel open
		Workbook wb = WorkbookFactory.create(fis);
		 //navigating to sheet name
		Sheet sh = wb.getSheet("Sheet1");
		Row rw = sh.getRow(1);
		Cell cc = rw.getCell(2);
		String cellvalue = cc.getStringCellValue();
		System.out.println("cellvalue-->>  "+cellvalue);
	}

}
