package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class drivergetWindowHandle {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		/*String url = "https://www.flipkart.com/gaming/pr?sid=4rr&fm=neo%2Fmerchandising&iid=M_8beaf405-29e9-4076-96de-d5497e595b66_2_X1NCR146KC29_MC.KNZMLYJKU5N0&otracker=hp_rich_navigation_5_2.navigationCard.RICH_NAVIGATION_Electronics~Gaming_KNZMLYJKU5N0&otracker1=hp_rich_navigation_PINNED_neo%2Fmerchandising_NA_NAV_EXPANDABLE_navigationCard_cc_5_L1_view-all&cid=KNZMLYJKU5N0";
		driver.get(url);
		
		String currenturl = driver.getCurrentUrl();
		System.out.println(currenturl);
		String title = driver.getTitle();
		System.out.println(title);
		
		//5) driver.getWindowHandle();
		String windowhandle = driver.getWindowHandle();
		System.out.println(windowhandle);      //this is server id 
		
		//6) driver.getWindowHandles();
		System.out.println(driver.getWindowHandles());
		*/
		
		//findElement through((by ID) - single element  - set format(unique vlue)
		/*
		String url1 = "https://www.google.com/?zx=1756385476876&no_sw_cr=1";
		driver.get(url1);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());;
	WebElement search =	driver.findElement(By.id("APjFqb"));
	search.click();
	search.sendKeys("amazon");
	Thread.sleep(2000);
	search.sendKeys(Keys.BACK_SPACE);
	Thread.sleep(2000);
	search.sendKeys(Keys.BACK_SPACE);
	Thread.sleep(2000);
	search.sendKeys(Keys.BACK_SPACE);
	Thread.sleep(2000);
	search.sendKeys(Keys.BACK_SPACE);
	search.sendKeys(Keys.BACK_SPACE);
	search.sendKeys(Keys.BACK_SPACE);
	
	search.sendKeys(Keys.ARROW_DOWN);
	Thread.sleep(2000);
	search.sendKeys(Keys.ARROW_DOWN);
	Thread.sleep(2000);
	search.sendKeys(Keys.ARROW_DOWN);
	Thread.sleep(2000);
	search.sendKeys(Keys.ARROW_DOWN);
	Thread.sleep(2000);
		search.sendKeys(Keys.ENTER);
		*/
		
		//findElement through((by NAME) - single element  - set format(unique vlue)
		String url2 = "https://www.facebook.com/";
		driver.get(url2);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());;
	WebElement search =	driver.findElement(By.name("email"));
	search.click();
	search.sendKeys("lavkush");
	Thread.sleep(2000);
		
		//Thread.sleep(3000);
		//driver.close();
	}

}
