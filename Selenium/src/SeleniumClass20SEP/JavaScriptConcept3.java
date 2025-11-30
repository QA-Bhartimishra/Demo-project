package SeleniumClass20SEP;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptConcept3 {
static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		// Scrolling
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	    WebElement searchbar = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].value='shoes'", searchbar);
	    Thread.sleep(3000);
	    searchbar.sendKeys(Keys.ENTER);
	    
	    
        driver.close();
	}

}
