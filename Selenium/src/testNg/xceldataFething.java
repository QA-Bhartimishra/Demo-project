package testNg;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class xceldataFething {

		
		    @Test(dataProvider = "dp")  
		    public void fblogin(String user, String password) {
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		        driver.get("https://www.facebook.com/");
		        WebElement userId = driver.findElement(By.cssSelector("input#email"));
		        WebElement password1 = driver.findElement(By.cssSelector("[type='password']"));
		        WebElement login = driver.findElement(By.cssSelector("[name='login']"));
		        userId.sendKeys(user);
		        password1.sendKeys(password);   
		        
		    }
	
		    @DataProvider(name = "dp")
		    public Object[][] data_provider() throws Exception {
		        String path = "C:\\Users\\Recon\\Downloads\\Test data\\lavkush tax.xlsx";
		        FileInputStream file = new FileInputStream(path);
		   Workbook wb = WorkbookFactory.create(file);
		    //    XSSFWorkbook workbook = new XSSFWorkbook(file);
		      Sheet sheet = wb.getSheetAt(1);
	
		        int rowCount = sheet.getPhysicalNumberOfRows();
		        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
	
		        Object[][] data = new Object[rowCount - 1][colCount];
	
		        for (int i = 1; i < rowCount; i++) {
		            Row row = sheet.getRow(i);
		            for (int j = 4; j <colCount; j++) {
		                Cell cell = null;
		              
		              if(row!=null) {
		            	  
		            	  cell= row.getCell(j,Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
		            	  
		              }
		              if(cell==null) {
		            	  
		            	   data[i - 1][j] = "";
 
		              }
		             else {
		            	  
		            	  data[i - 1][j] = cell.getStringCellValue();
		            	  
		              }
		              
		            }
		        }
	
		        wb.close();
		        file.close();
		        return data;
		    
	
		    }}
//Log in or sign up to view
//See posts, photos and more on Facebook.
 

		    


