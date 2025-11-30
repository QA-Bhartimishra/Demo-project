package DAY45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class DataProviderDemo {

	WebDriver driver;
	
	@BeforeClass
	void SetUp() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
    @Test(dataProvider="dp")
	void TestLogin(String email,String pwd) throws InterruptedException {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.name("email")).sendKeys(email);
		driver.findElement(By.name("password")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(2000);
		
		boolean status = driver.findElement(By.xpath("//h2[.='My Account']")).isDisplayed();
		if(status==true) {
			driver.findElement(By.xpath("//a[.='Logout']")).click();
			Assert.assertTrue(true);
		}
		else {
			Assert.fail();
		}
	}
    
    @AfterClass
    void tearDown() {
	driver.close();
	
}
  //this name attribute is compulsory in @dataprovider
	@DataProvider(name="dp",indices= {0,1})       //indices - which index data will run
   Object[][] loginData() {
	   Object data[][] = {{"abc@gmail.com", "test123"},
			              {"xyz@gmail.com", "test101"},
	                      {"john@gmail.com", "test@11"},
	                      {"bhartitiwari1706@gmail.com", "bharti@123"},
	                      {"joney@gmail.com", "test@321"}};
	   
			   return data;
	   //dataprivider methods always return teo dimention array only even if u have 10 coloumns .
			   //cause 2 dimention arrays create n no of coloumn and rows
	   }
	   
	   
	   
   }
    
    
    
    
	

