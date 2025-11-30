package DAY23;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorLocator {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();         //maximize the browser window
		
		//CSS selector
		//1) - tag id  =  tag#id value
		/*
		WebElement searchbar = driver.findElement(By.cssSelector("input#small-searchterms"));
		//or
		//WebElement searchbar = driver.findElement(By.cssSelector("#small-searchterms")); - without tagname
		searchbar.sendKeys("Apple MacBook Pro");
		*/
		
		/*
		WebElement searchbutton = driver.findElement(By.xpath("//button[.='Search']"));
		searchbutton.click();
		WebElement product = driver.findElement(By.xpath("//a[.='Apple MacBook Pro']"));
		product.click();
	    WebElement addtocard = driver.findElement(By.xpath("//button[.='Add to cart']"));
	    addtocard.click();
	    */
		
		
		//2) - tag class  =  tag.classname value (tagname is optional)
		//WebElement searchbar = driver.findElement(By.cssSelector("input.search-box-text"));  //classname = search-box-text ui-autocomplete-input
		//searchbar.sendKeys("HTC smartphone");     //after space we have to remove and rest use as class name(search-box-text)
		
		
		//3) - tag attribute  - tag[attribute='attribute value']
		//WebElement searchbar = driver.findElement(By.cssSelector("input[type='text']"));
		//WebElement searchbar = driver.findElement(By.cssSelector("input[name='q']"));
		//WebElement searchbar = driver.findElement(By.cssSelector("input[placeholder='Search store']"));
		//searchbar.sendKeys("HTC smartphone");
		
		
		//4) - tag class attribute  - tag.classnamevalue[attribute='attribute value']
		//id and class not allowed in tag class attribute
		//WebElement searchbar = driver.findElement(By.cssSelector("input.search-box-text[placeholder='Search store']"));
		//searchbar.sendKeys("HTC smartphone");
		
		
		
		
	}

}
