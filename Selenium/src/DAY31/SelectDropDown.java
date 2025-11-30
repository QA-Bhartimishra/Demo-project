package DAY31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drpcountyEle = driver.findElement(By.xpath("//select[@id='country']"));  //always tag name will be select
		Select drpcountry = new Select(drpcountyEle);
		
		//3 way to select the value from the dropdown options
		//a)selectByVisibleText()
		//drpcountry.selectByVisibleText("France");
		
		//b)selectByValue("")
		//drpcountry.selectByValue("usa");
		
		//c)selectByIndex() - index start from 0
		//drpcountry.selectByIndex(5);
		
		
		//Capture the options from the dropdown
		List<WebElement> options = drpcountry.getOptions();
		System.out.println("Number of options in a drop down"+options.size());
		
		//printing the option
		//1) normal for loop
		/*
		for(int i=0;i<options.size();i++)
		{
          System.out.println(options.get(i).getText());
		}*/
		
		//2) Enhanced for loop
		for(WebElement op:options)
		{
			System.out.println(op.getText());
		}
		
		
		
	}

}
