package DAY46;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
//if we want ot implement lishener class in this not in xml we have to approach this method
//we always preferd listener class into xml 
@Listeners(DAY46.MyListener.class)

public class OrangeHRMLishener {
WebDriver driver;
	
	@BeforeClass
	void SetUp() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
    @Test(priority=1)
	void TestLogo() {
		
    	boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
    	Assert.assertEquals(status, true);
	}
    
    @Test(priority=2)
   	void TestURL() {
   		Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/");
   	}
    
    @Test(priority=3,dependsOnMethods= {"TestURL"})
   	void TestHomePageTitle() {
   		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
   	}

    
    @AfterClass
    void tearDown() {
	driver.close();}
	
	
		
}
