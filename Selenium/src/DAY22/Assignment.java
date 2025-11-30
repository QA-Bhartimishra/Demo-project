package DAY22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();  
		//total no of links and print it 
				List<WebElement>links=driver.findElements(By.tagName("a"));
				System.out.println("Total No of link in app:"+links.size());
				for(int i=0;i<=links.size()-1;i++)
				{
					//System.out.println(links.get(i));	
					//or
					WebElement link = links.get(i);
					System.out.println(link);
				}
				
				
				
				
         	//total no of images 
				List<WebElement>images=driver.findElements(By.tagName("img"));
				System.out.println("Total No of images in app:"+images.size());
				
				//click on any product link using linktext/partiallinktext
				WebElement product = driver.findElement(By.linkText("Iphone 6 32gb"));
				product.click();		
	}

}
