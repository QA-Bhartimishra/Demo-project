package DAY28;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) throws IOException {
		//driver.get() - accept URL in string format only.
		//driver.navigate().to() - accept URL in string format only & URL object format.
		
		WebDriver driver = new ChromeDriver();
		//driver.get("https://demo.nopcommerce.com/");
		//1st approach
		//driver.navigate().to("https://demo.nopcommerce.com/");
	
		//2nd approach
		//URL myurl = new URL("https://demo.nopcommerce.com/");
		//driver.navigate().to(myurl);
		
		//driver.navigate().to("https://demo.nopcommerce.com/");
		driver.navigate().to("https://www.flipkart.com/");
		
		driver.navigate().back();     //	driver.navigate().back();  - for the single url we can also use this
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();           //		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();
		
		//getWindowhandle - return the id of current windows
		//getWindowhandles - returns the ids of multiple browser windows
	}

}
