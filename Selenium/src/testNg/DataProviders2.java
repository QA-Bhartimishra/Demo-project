package testNg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class DataProviders2{

	WebDriver driver;
	
	@Parameters({"browserName","Url"})
	@BeforeTest
	public void openBrowser(String browser,String url) throws Exception {
		
		if(browser.equals("chrome")) {
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(url);
		}
		else{throw new Exception("please check your browser");}
	}
	
	@Test(dataProvider="loginCreds")
        public void loginFb(String emailid,String password) throws Exception {
		Thread.sleep(3000);
		WebElement usedID = driver.findElement(By.id("email"));
		usedID.sendKeys(emailid);
        	Thread.sleep(3000);
        	WebElement password1 = driver.findElement(By.id("pass"));
        	password1.sendKeys(password);
        	Thread.sleep(3000);
        	password1.sendKeys(Keys.ENTER);
        	
            
        	//driver.close();
           //Assert.fail();
        	
        }
	@DataProvider(name="loginCreds")
	public Object[][] dataset() {
		Object [][]data = new Object[4][2];
		//1st dataset
		data[0][0] = "bharti@gmail.com";
		data[0][1] = "password";
		//2nd dataset
				data[1][0] = "bharti1@gmail.com";
				data[1][1] = "password1";
				//3rd dataset
				data[2][0] = "bharti2@gmail.com";
				data[2][1] = "password2";
				//4th dataset
				data[3][0] = "bharti3@gmail.com";
				data[3][1] = "password3";
		return data;
	}
}
