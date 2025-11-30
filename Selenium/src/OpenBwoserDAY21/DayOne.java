package OpenBwoserDAY21;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
public class DayOne  {

	public static void main(String[] args) throws Exception {
		/*
		WebDriver cd=new ChromeDriver();
		cd.get("https://www.facebook.com/");
		String currecturl=cd.getCurrentUrl();
		Thread.sleep(3000);   //3sec
		//cd.quit();
		cd.close();
		*/
		
		/*
		//Day 1 by pawan sir
		//1)Launch browser(chrome)
		ChromeDriver driver = new ChromeDriver();
		//WebDriver driver = new ChromeDriver();
		//2)Open Url https://demo.opencart.com/
		driver.get("https://www.flipkart.com/");
		//driver.get("https://www.opencart.com/");       //title = "Your Store"
		//3) validate title should be "Online Shopping India Mobile, Cameras, Lifestyle & more Online @ Flipkart.com"
		System.out.println(driver.getTitle());
		String act_title = driver.getTitle();
		if(act_title.equals("Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!"))
		{System.out.println("Test case Pass");}
		else
		{System.out.println("Test case Fail");}
		//driver.close();
		*/
		
		
		    //not solve
		//1)Launch browser(chrome)
				ChromeDriver driver = new ChromeDriver();
		//2)Open Url https://www.opencart.com/
		driver.get("https://demo.opencart.com/");
		//3) validate title should be "OpenCart - Open Source Shopping Cart Solution"
		String act_title = driver.getTitle();
		if(act_title.equals("OpenCart - Open Source Shopping Cart Solution"))
		{System.out.println("Test case Pass");}
		else
		{System.out.println("Test case Fail");}
	    //close browser
		 //driver.close();
		
		
		
		//Chrome >> ChromeDriver
		 //Edge >> EdgeDriver
		//Firefox>>GeckoDriver
		 //Safari >>Need to check 
		
		//Assignment 1-
		/*
		//1)Launch browser(chrome)
		ChromeDriver driver = new ChromeDriver();
		//2)Open Url https://demo.nopcommerce.com/
		driver.get("https://demo.nopcommerce.com/");
		//3) validate title should be "nopCommerce demo store. Home page title"
		String act_title = driver.getTitle();            //nopCommerce demo store. Home page title
		System.out.println(driver.getTitle());
		if(act_title.equals("nopCommerce demo store. Home page title"))
				{System.out.println("Test passed");}
		else {System.out.println("Test failed");}
		
		//driver.close();
		//or
		//driver.quit();
		 */
	}

}
