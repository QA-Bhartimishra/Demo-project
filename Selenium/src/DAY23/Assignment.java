package DAY23;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) throws InterruptedException {
		/*WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();  
			*/
		
		//cssselector  - tag.class
		/*
		WebElement searchbar = driver.findElement(By.cssSelector("input.Pke_EE"));
		searchbar.sendKeys("mobile");
		*/
		
		//cssselector  - tag[attribute='value']
		/*
		WebElement flipkart = driver.findElement(By.cssSelector("img[title='Flipkart']"));
		flipkart.click();
		*/
		
		
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize(); 
		//cssselector  - tag#idvalue
	    /*
		WebElement searchbar = driver.findElement(By.cssSelector("input#twotabsearchtextbox"));
		searchbar.sendKeys("shoes");
		searchbar.sendKeys(Keys.ENTER);
		*/
		
		
		//cssselector  - tag.classvalue[attribute='value']	
		WebElement amazon = driver.findElement(By.cssSelector("a.nav-logo-link[aria-label='Amazon']"));
		amazon.click();
		
		
	}

}
