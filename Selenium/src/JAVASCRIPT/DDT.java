package JAVASCRIPT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;

public class DDT {

	public static void main(String[] args) throws FileNotFoundException,Exception {
		/* Let the java know where is excel sheet 
		 * FileInputStream f1=new FileInputStream("Give the location of the excel sheet");
		 * 2) open the excel sheet
		 * WorkbookFactory.create ->open the sheet"
		 * 3) Go to the right sheet
		 * sheet 1,sheet 2,sheet3,login,payment sheet
		 * 4) Go to the right row - getrow"
		 * 5) Go to the right coloum - getcell"
		 * 6) Fetching the value - getstringcellvalue"
		 */
		FileInputStream fis = new FileInputStream("");
		WorkbookFactory.create(fis);   //OPEN
	}

}
