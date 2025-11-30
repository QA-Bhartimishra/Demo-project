package JAVASCRIPT;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptConcept {
static WebDriver driver;
	public static void main(String[] args) throws Exception {
		// Scrolling   - java selenium scrolling ko support nhi krna thats why java script ka use krte hai
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		
		WebElement a1 = driver.findElement(By.xpath("//a[.='About Amazon']"));
		Dimension dim = a1.getSize();
		int h = dim.getHeight();
		int w = dim.getWidth();
		System.out.println("height "+h);
		System.out.println("width "+w);
		
        //coordinates - location of elements
		Point location = a1.getLocation();
		int x = location.getX();    //point bhi int ki jagah ho sakta hai
		int y = location.getY();
		System.out.println(x);
		System.out.println(y);
		
		
		//scrolling concept
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy("+x+","+y+")");
		//js.executeScript("window.scrollBy(0,1200)");
		//Thread.sleep(5000);
		//js.executeScript("window.scrollBy(0,-800)");
		Thread.sleep(5000);
		driver.close();
	}

}
