package SeleniumClass;

import java.awt.Window;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class que1 {

	public static void main(String[] args) throws Exception {
		ChromeDriver cd = new ChromeDriver();
		cd.get("https://www.flipkart.com/");
		System.out.println(cd.getWindowHandle());
		System.out.println(cd.getWindowHandles());
		System.out.println(cd.getCurrentUrl());
		cd.manage().window().maximize();
		WebElement searchbar = cd.findElement(By.xpath("//input[@type='text']"));
		searchbar.click();
		searchbar.sendKeys("mobile");
		searchbar.sendKeys(Keys.ENTER);
		WebElement product = cd.findElement(By.xpath("//div[@class='KzDlHZ']"));
		//WebElement product = cd.findElement(By.xpath("//div[.='Google Pixel 10 (Frost, 256 GB)']"));
		product.click();
		Thread.sleep(40000);
		//double window handle
		Set<String> handle = cd.getWindowHandles();
		Iterator<String> windows = handle.iterator();
		String parentwindow = windows.next();
		String childwindow = windows.next();
		Thread.sleep(3000);
		cd.switchTo().window(childwindow);
		Thread.sleep(3000);
		WebElement addToCart = cd.findElement(By.cssSelector("button[class='QqFHMw vslbG+ In9uk2']"));
		addToCart.click();
		
		
		
		
	}

}
