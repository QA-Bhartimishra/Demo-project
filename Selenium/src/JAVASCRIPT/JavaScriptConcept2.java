package JAVASCRIPT;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptConcept2 {
	static WebDriver driver;
	public static void main(String[] args) throws Exception {
		
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		WebElement searchbar = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		//javascript version in place of sendkeys
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].value='shoes'", searchbar);
		Thread.sleep(3000);
		searchbar.sendKeys(Keys.ENTER);
		
	}

}
