package SeleniumClass;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class que2 {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver(); 
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebElement continueshopping = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		continueshopping.click();
		WebElement searchbox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchbox.sendKeys("shoes");
		searchbox.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		WebElement shoes = driver.findElement(By.xpath("//span[.='Halo Men’s Premium Dual-Tone Slip-On Sneakers']"));
		shoes.click();
		Thread.sleep(3000);
		Set<String> handle = driver.getWindowHandles();
		Iterator<String> window = handle.iterator();
		String parentwind = window.next();
		String childwind = window.next();
		Thread.sleep(3000);
		driver.switchTo().window(childwind);
		Thread.sleep(3000);
		WebElement addToCart = driver.findElement(By.cssSelector("#add-to-cart-button"));
		addToCart.click();
		
		
	}

}
