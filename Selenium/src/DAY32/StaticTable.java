package DAY32;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1)Find the total no of rows in a table
		 int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		 //int row = driver.findElements(By.tagName("tr")).size();  //- this is also right if u have only one table in the webpage
		System.out.println("No of rows: "+rows);   //7
		
		//2)Find the total no of coloum in a table
		int cols = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		//int cols = driver.findElements(By.tagName("th")).size();   //single table we can use this
		System.out.println("No of column: "+cols);
		
		//3)Read the data from specific rows and column(ex: 5th row and 1st column)
	    String bookname = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(bookname);    //Master In Selenium
		
		String subject = driver.findElement(By.xpath("//table[@name='BookTable']//tr[7]//td[3]")).getText();
		System.out.println(subject); //
		
		
		//4)Read data from all the rows and columns 
		/*
		  for(int r=2;r<=rows;r++)
		{
			for(int c=1;c<=cols;c++) {
				String value = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				//very important xpath me parameter pass krne k liye ("+r+"),("+c+")
				//System.out.println(value);
				System.out.println(value+"\t");    //the data will be in tabular form
			}
		}
		*/
		
		//5)print book names whose author is mukesh
		/*
		for(int r=2;r<=rows;r++) {
			String authorname = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			
			if(authorname.equals("Mukesh"))
			{String booknames = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
			System.out.println(booknames+"\t"+authorname);
			}
			}*/
		
		//6) find total price of all the books
		int total=0;
		for(int r=2;r<=rows;r++) {
			String price = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			total = total+Integer.parseInt(price);
			}System.out.println("Total price of the boos: "+total);   //7100
			
		
	}

}
