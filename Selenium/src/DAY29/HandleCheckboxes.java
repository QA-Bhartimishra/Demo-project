package DAY29;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxes {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1)Select Specific checkbox
		//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
		//2)Select all the checkbox
		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println(checkboxes.size());
	     //Approach 1 - select all the boxes with the help of for loop
		/*
		for(int i=0;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}*/
		
		//Approach 2 - Enhanced for loop
		/*for(WebElement checkbox:checkboxes)
		{checkbox.click();}*/
		
		//Select last 3 checkboxes
		//total no of checkboxes-How many checkboxes want to select=starting index(7-3=4 is starting index)
		/*for(int i=4;i<checkboxes.size();i++)
		{checkboxes.get(i).click();}*/
		
		//Select first 3 checkboxes
		//then we have to choos checkbox length is less than 3 
		/*for(int i=0;i<3;i++)
		{checkboxes.get(i).click();}*/
		
		
		//Unselect checkboxes if they are selected
		for(int i=0;i<3;i++)
		{checkboxes.get(i).click();}
		Thread.sleep(5000);
		
		for(int i=0;i<checkboxes.size();i++)
		{
			if(checkboxes.get(i).isSelected())
			{checkboxes.get(i).click();}
		}
	}

}
