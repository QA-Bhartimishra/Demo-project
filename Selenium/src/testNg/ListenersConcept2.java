package testNg;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(value= {testNg.ListenerConcept.class})
public class ListenersConcept2 {

	public static WebDriver driver;       //taki hum is driver ka use listener concept class me kar sake
	//we can use classname.driver in project level
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	@Test
	public void openUrl() throws Exception {
	
	driver.get("https://facebook.com");
		Assert.assertEquals(false, true);
	}
	
   @Test
    public void pass() throws Exception {
	
	driver.get("https://facebook.com");
	Assert.assertEquals(true, true);
}
	
	
	
	
}
