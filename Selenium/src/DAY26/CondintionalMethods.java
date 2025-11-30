package DAY26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CondintionalMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//isDisplayed() - use for all type of element - [we can check display status of the element]
	WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		System.out.println("Display status og logo: "+logo.isDisplayed()); //true
		//or
		boolean status = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
		System.out.println("Display status og logo: "+status);
		
		//isEnabled() - use for input box,check box,dropdown,radis buttons- [we can check eanble/disable status of the element]
		boolean firstname = driver.findElement(By.xpath("//input[@name='FirstName']")).isEnabled();
		System.out.println("Enable status: "+firstname);     //true
		
		//isSelected() - [we can chceck the element is selected or not]
		WebElement male_rd = driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female_rd = driver.findElement(By.xpath("//input[@id='gender-female']"));
		System.out.println(male_rd.isSelected());    //false
		System.out.println(female_rd.isSelected());  //false
		
		System.out.println("After selecting female....");
		male_rd.click();
		System.out.println(male_rd.isSelected());     //true
		
		System.out.println("After selecting female....");
		female_rd.click();
		System.out.println(female_rd.isSelected());   //true
		
		
		boolean newsletter = driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
		System.out.println("newsletter checkbox status:"+newsletter);
	}

}
