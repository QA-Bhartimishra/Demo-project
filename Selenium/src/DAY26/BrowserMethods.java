package DAY26;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMethods {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		//WebElement continueshopping = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		//continueshopping.click();
		WebElement searchbox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchbox.click();
		searchbox.sendKeys("shoes for women");
		searchbox.sendKeys(Keys.ENTER);
		Thread.sleep(4000);
		WebElement product = driver.findElement(By.xpath("//span[.='Women Casual Sneakers Shoes CNV6053']"));
		product.click();
		
		Thread.sleep(4000);
		driver.close();   //close single browser window whenever driver is focused
		//driver.quit();   //close all the browser windows

	}

}
