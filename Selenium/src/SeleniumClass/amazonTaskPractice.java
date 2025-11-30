package SeleniumClass;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazonTaskPractice {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize(); 
		WebElement continueshoppingbutton = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		continueshoppingbutton.click();
	   WebElement searchbar = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
	   searchbar.sendKeys("mobile");
	   searchbar.sendKeys(Keys.ENTER);
	   
	   List<WebElement> addToCart = driver.findElements(By.xpath("//button[@name='submit.addToCart']"));
	   int count=0;
	   /*
	   for(WebElement addToCartbutton:addToCart)
	   {addToCartbutton.click();
	   count++;
	   if(count==5) {break;}
	   }*/
	   
	   //or
	Iterator<WebElement> addToCartbutton =  addToCart.iterator();
	while(addToCartbutton.hasNext())
	{addToCartbutton.next().click();
	count++;
	if(count==5) {break;}
	}
	  
	   
	}

}
