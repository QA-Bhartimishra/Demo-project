package SeleniumClass20SEP;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptConcept {
static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		// Scrolling
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	    WebElement element = driver.findElement(By.xpath("//a[.='Amazon Science']"));
	    //element.click();
	    
	    //when u have to find the height and width of the element
	    Dimension  dim = element.getSize();
	    int height = dim.height;
	    int width = dim.width;
	    System.out.println(height);
	    System.out.println(width);
	    
	    
		//coordination (means location of element)
         //size and location of any element
         Point location = element.getLocation();
		int x = location.getX();
		int y = location.getY();
        System.out.println(x);
        System.out.println(y);
        
        
        
        //for scrolling we have to use javascript
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy("+x+","+y+")");
        /*js.executeScript("window.scrollBy(0,600)");
        Thread.sleep(3000);
        js.executeScript("window.scrollBy(0,-600)");*/
        Thread.sleep(3000);
        driver.close();
	}

}
