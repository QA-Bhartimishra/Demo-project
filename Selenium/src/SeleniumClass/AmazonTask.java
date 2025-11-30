package SeleniumClass;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonTask {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();     //to import the element CONTROL+SHIFT+O
		//WebElement continueshoppingbutton = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		//continueshoppingbutton.click();
		WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
		searchbar.sendKeys("Laptop");
		searchbar.sendKeys(Keys.ENTER);
		
		List<WebElement> addToCart = driver.findElements(By.xpath("//button[@name='submit.addToCart']"));
		int count=0;
		//Iterator<WebElement> AddToCart = addToCart.iterator();
		    /*while(AddToCart.hasNext()) {
			WebElement button = AddToCart.next();       //or AddToCart.next().click();
		    button.click(); // or some other action
			count++;
			Thread.sleep(3000);
			if(count==10) {break;}
			*/
		//or
		for(WebElement AddToCartbutton:addToCart) {AddToCartbutton.click();
		Thread.sleep(3000);
		count++;
		if(count==10)
			{break;}}
		
		
		
	}

}
