package SeleniumClass;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class que {

	public static void main(String[] args) throws Exception {
		/*
		 ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=14323813566669362833&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9303196&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	
	WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
	searchbar.click();
	searchbar.sendKeys("shoes");  //or searchbar.sendKeys("shoes"+Keys.ENTER)
	searchbar.submit();            //OR searchbar.sendKeys(Keys.ENTER);
	 Thread.sleep(4000);
	 driver.close();
	
	*/
	
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		//WebElement continueshopping = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		//continueshopping.click();
		WebElement searchbox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchbox.click();
		searchbox.sendKeys("shoes for women");
		searchbox.sendKeys(Keys.ENTER);
		System.out.println(driver.getCurrentUrl());
		//System.out.println(driver.getPageSource());
		System.out.println(driver.getTitle());
		System.out.println(driver.getWindowHandle());

	Thread.sleep(4000);
	WebElement product = driver.findElement(By.xpath("//span[.='Women Casual Sneakers Shoes CNV6053']"));
	product.click();

      Set<String> handle = driver.getWindowHandles();
      Iterator<String> window =handle.iterator();
      String pwin = window.next();
      String cwin = window.next();
      driver.switchTo().window(cwin);
	WebElement addtoCart = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
	addtoCart.click();
	
	
	
	
	//WebElement product1 = driver.findElement(By.xpath("//span[.='Women Alice Running Shoes']"));
	//product1.clear();
	//WebElement addtoCart1 = driver.findElement(By.id("add-to-cart-button"));
	//addtoCart1.click();
	//searchbar.clear();    //it will clear the searchbar enter value
	//driver.close();
	
	
	}

}
