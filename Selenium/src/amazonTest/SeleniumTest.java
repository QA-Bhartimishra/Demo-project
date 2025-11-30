package amazonTest;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SeleniumTest {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		/*
		//1) How do you locate an element? What are the different methods for locating an element? Write the syntax for each. 
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		try {
		driver.findElement(By.xpath("//button[.='Continue shopping']")).click();
		System.out.println("Click Continue shopping button");}
		catch(Exception e) {
			 System.out.println("No Continue Shopping button found, moving on...");
		}
		driver.findElement(By.id("nav-logo-sprites")).click();
		List<WebElement> image = driver.findElements(By.tagName("img"));
		System.out.println("Total image:"+image.size());
		WebElement searchbar = driver.findElement(By.name("field-keywords"));
		searchbar.sendKeys("shoes");
		searchbar.sendKeys(Keys.ENTER);
		driver.findElement(By.xpath("//span[.='Men Lace Up Sneaker Shoes']")).click();
		Thread.sleep(2000);
        driver.findElement(By.linkText("Sell")).click();
        driver.findElement(By.partialLinkText("Deals")).click();
        
        List<WebElement> headerlinks = driver.findElements(By.className("nav-opt-sprite"));
		System.out.println("headerlinks:"+headerlinks.size());
		
		driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys("iphone");
		*/
		
		/*
		//2) What is Shadow DOM, and how do you handle it?  
		//Shadow DOM (Shadow Document Object Model) is a web standard that allows developers to create encapsulated, isolated DOM trees inside HTML elements.
		WebDriver driver = new ChromeDriver();
        driver.get("https://www.airindia.com/");
        Thread.sleep(3000);
        driver.manage().window().maximize();
        WebElement accept  = driver.findElement(By.xpath("(//button[.='Accept All'])[1]"));        
        accept.click();

        WebElement parentofshadowroot = driver.findElement(By.xpath("//ai-radio-group[@class='hydrated']"));
        WebElement oneway = parentofshadowroot.getShadowRoot().findElement(By.cssSelector("#radio0"));
        oneway.click();
        Thread.sleep(3000);
        driver.close();
		*/
		
		
		//3) How do you handle auto-suggestions? 
		/*
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		WebElement searchbar = driver.findElement(By.name("q"));
		searchbar.sendKeys("iphone");
		List<WebElement> autosuggetion = driver.findElements(By.xpath("//ul[@role='listbox']//div[@role='option']"));
		System.out.println("Autosuggetion Size: "+autosuggetion.size());
		
		for(WebElement suggestion:autosuggetion) {System.out.println(suggestion.getText());}
		*/
		
		/*
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		WebElement searchbar = driver.findElement(By.name("field-keywords"));
		searchbar.sendKeys("iphone");
		Thread.sleep(3000);
		List<WebElement> autosuggetion = driver.findElements(By.xpath("//div[@role='grid']//div[@role='button']"));
		System.out.println("Autosuggetion Size: "+autosuggetion.size());
		
		for(WebElement suggestion:autosuggetion) {System.out.println(suggestion.getText());}
		*/
		
		/*
		//4) How do you find broken links on Amazon’s homepage?
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(1000);
	
		List<WebElement> alllinks = driver.findElements(By.tagName("a"));
		int linkcount = alllinks.size();
		System.out.println(linkcount);
		int count=0;
		for(WebElement link:alllinks) {
			String linkname = link.getDomAttribute("href");
			count++;
			try {
			URL u1 = new URL(linkname);
			HttpURLConnection connection = (HttpURLConnection) u1.openConnection();
			connection.connect();
			int code = connection.getResponseCode();
			
			if(code>=400) {
				 System.out.println(count+" "+linkname + " --> Broken Link (Status: " + code + ")");
	        } else {
	            System.out.println(count+" "+linkname + " --> Valid Link (Status: " + code + ")");
	        }
			} catch (IOException e) {
				System.out.println(linkname + " --> Exception / Possibly Broken Link");
			}
			}*/
		
		
		/*
		//5) How do you handle IFrames, and why do we need them (for security purposes)? Explain `.switchTo().frame()` method.  
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//Frame 1
		WebElement frame1 = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame1);     //passed frame  as a webelement //switch to frame1	
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
		
		//from frame 1 to go back to page 
		driver.switchTo().defaultContent();    //go back to page 
		
		//frame 2 
		WebElement frame2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Selenium");
		driver.switchTo().defaultContent();   //go back to page 
		
		
		//frame 3 - iframe is available
		WebElement frame3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("java");
		
		//inner iframe  - part of frame 3
		driver.switchTo().frame(0);        //indexing followes when we have single iframe 
		
		driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']")).click();
		
		driver.switchTo().defaultContent();
		*/
		

		/*
		//6) How will you scroll to the bottom of Amazon’s website using JavaScriptExecutor?  
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	    WebElement element = driver.findElement(By.xpath("//a[.='Amazon Science']"));
	    //element.click();

        Point location = element.getLocation();
		int x = location.getX();
		int y = location.getY();
        System.out.println(x);
        System.out.println(y);

        //for scrolling we have to use javascript
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy("+x+","+y+")");
        Thread.sleep(3000);
        driver.close();
		*/
		
		
		/*
		//7) How will you perform drag and drop of an element? 
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Static.html");
		driver.manage().window().maximize();
        WebElement dragelement = driver.findElement(By.cssSelector("img#node"));    
        WebElement droparea = driver.findElement(By.cssSelector("div#droparea"));     
		
		Actions act = new Actions(driver);
		act.dragAndDrop(dragelement, droparea).perform();
		*/
		
		
		
		//8) How will you take unique screenshots for the "Add to Cart" action on Amazon’s homepage?
		
		
		
		
		
		
	}

}
