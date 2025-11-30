package SeleniumClass20SEP;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DDT {

	public static void main(String[] args) throws Exception {
		/*
		1) Let the java know where is excel sheet
         FileInputStream f1 = new FileInputStream("Give the location of the excel sheet")
		2) open the excel sheet
          WorkbookFactory.create --->open the sheet
        3) go to the right sheet  --->getsheet
          sheet1,sheet2,sheet3 ,login ,payment sheet
        4) go to the right row
             "getrow"
         5)go to the right row -->"getcell"
         6) Fetching the value --->"getstringcellvalue"
         */
		
		
		//file path
		FileInputStream fis = new FileInputStream("C:\\Users\\Recon\\Downloads\\Test data\\lavkush tax.xlsx");
		//excel file open
		Workbook wb = WorkbookFactory.create(fis);      //open the sheet
		//get the sheet
		Sheet sh = wb.getSheet("Sheet1");       //navigation to the sheet name
		//get the row
          Row rw = sh.getRow(2);
          Cell cl = rw.getCell(0);      //(0,1(row,colloum))
          String cellvalue =  cl.getStringCellValue();
          System.out.println(cellvalue);
		 
		
		
		
		
		
		
	}

}
