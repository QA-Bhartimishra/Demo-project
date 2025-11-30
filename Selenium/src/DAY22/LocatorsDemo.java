package DAY22;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class LocatorsDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();    //webDriver is an INTERFACE And ChromeDriver is a class.
		//driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();           //to maximize the window
		//finfElement - locate single element
		//name
		//driver.findElement(By.name("q")).sendKeys("teeshirt");
		//WebElement element = driver.findElement(By.name("q"));
		//element.sendKeys("pants");
		
		
		//id
	//boolean logodisplaystatus = driver.findElement(By.id("logo")).isDisplayed();      //opencart
		//System.out.println(imagedisplaystatus);
	
		
	//LinkText and partialLinkText
		//driver.findElement(By.linkText("Tablets")).click();
		//driver.findElement(By.partialLinkText("Tab")).click();    //tablet,table,

		
		
		//findElements - locate multiple/group of element
		
		//className - use for multiple/group of elements 
		//List<WebElement>headerlink = driver.findElements(By.className("_38VF5e"));
		//System.out.println("Total no of headerlink"+headerlink.size());
		
		//tagName - getting group of elements
		//List<WebElement>links = driver.findElements(By.tagName("a"));
		//System.out.println("Total no of links in webpage:"+links.size());
		//total images
		//List<WebElement>image = driver.findElements(By.tagName("img"));
		//System.out.println("Total no of images in webpage:"+image.size());
		
		
		
		
		
	}

	
	}


