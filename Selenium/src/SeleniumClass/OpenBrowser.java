package SeleniumClass;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class OpenBrowser {
String url = "https://www.amazon.com/";
	public static void main(String[] args) throws Exception {
		//1) browser open
		ChromeDriver driver = new ChromeDriver();     //constructor calling by object
		//or
		//WebDriver driver = new ChromeDriver();            //webdriver is a interface(parent class of everything)
		//EdgeDriver driver1 = new EdgeDriver();
		//FirefoxDriver driver2 = new FirefoxDriver();
		//SafariDriver driver3 = new SafariDriver();      //IOS me use krenge
		
		//2) URL navigation
		/*String url = "https://www.facebook.com/";
		driver.get(url);*/
		//or
		//driver.get("https://www.facebook.com/");
		//or(global variable)
		OpenBrowser mm = new OpenBrowser();    //gloable variable ko local banane k liye object creation
		//String url = "https://www.facebook.com/";
		String url = "https://www.flipkart.com/mobile-phones-store?param=4111&fm=neo%2Fmerchandising&iid=M_4a1063e0-995a-4037-b7f9-ba67ed93c98d_2_X1NCR146KC29_MC.AH1NTIJZ241Z&otracker=hp_rich_navigation_2_2.navigationCard.RICH_NAVIGATION_Mobiles%2B%26%2BTablets_AH1NTIJZ241Z&otracker1=hp_rich_navigation_PINNED_neo%2Fmerchandising_NA_NAV_EXPANDABLE_navigationCard_cc_2_L0_view-all&cid=AH1NTIJZ241Z";
		mm.url = url;
		driver.get(url);
		
		//3) driver.getCurrentUrl();
		String currenturl = driver.getCurrentUrl();
		System.out.println(currenturl);
		/*
		if(currenturl.contains("mobile"))
		{System.out.println("Test Case Pass");}
		else {System.out.println("Test Case Fail");}
		//this.url = url;

		if(mm.url.equalsIgnoreCase(currenturl))
		{System.out.println("User is Navigated");}
		else {System.out.println("User is not navigated");}
		
		*/
		
		//4) driver.getTitle();
		String title = driver.getTitle();
		System.out.println(title);
		
		Thread.sleep(4000);       //4s wait 
		driver.close();     //close me apna current link hatega //driver.quit(); - pura browser ko band krega
		
		
		
		
		
	}

}
