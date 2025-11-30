package SeleniumClass;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {

	public static void main(String[] args) throws Exception {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.nykaa.com/");           //tag[.='attribute value']xpath
		driver.manage().window().maximize();    //tag[@attribute='attribute value']xpath
		//tag#id             - //tag#^id
		//tag.class
		//tag[attribute='attribute value']
		//tag[attribute^='attribute value']    - partial attribute value will work in this
		//tag.classname[attribute='attribute value']
		//WebElement searchbar = driver.findElement(By.cssSelector("input[placeholder='Search on Nykaa']"));
		WebElement searchbar = driver.findElement(By.cssSelector("input.css-1upamjb"));
		searchbar.sendKeys("lipstick");
		searchbar.sendKeys(Keys.ENTER);
		WebElement product = driver.findElement(By.xpath("(//div[@class='css-xrzmfa'])[2]"));
		product.click();
		//do window ko kaise handle kre
		Set<String> handle = driver.getWindowHandles();
		Iterator<String> window = handle.iterator();
		String pwindow = window.next();
		String childwindow = window.next();
		driver.switchTo().window(childwindow);
		Thread.sleep(3000);
		
		WebElement AddtoCart = driver.findElement(By.xpath("//span[.='Add to Bag']"));
		AddtoCart.click();
	}

}
