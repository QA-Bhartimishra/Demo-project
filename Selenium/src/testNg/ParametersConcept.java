package testNg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class ParametersConcept {

	
	//ek hi test ko multiple browser me chalane ko crossbrowser testing hoti hai.
	//in xml file <parameter name ,value=""> 
	//test paraller run krne ho multiple browser me the suitname k bad---> paraller="tests"
	WebDriver driver;
	
	@Parameters({"browserName","Url"})
	@Test
	public void openBrowser(String browser,String url) throws Exception {
		
		if(browser.equals("chrome")) {
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(url);
		}
		else if(browser.equals("edge")) {
			driver=new EdgeDriver();
			driver.manage().window().maximize();
			driver.get(url);
		}
		else if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
			driver.manage().window().maximize();
			driver.get(url);
		}
		else{throw new Exception("please check your browser");}
	}
	
	

}
