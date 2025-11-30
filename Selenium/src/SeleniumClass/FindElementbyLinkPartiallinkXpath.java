package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementbyLinkPartiallinkXpath {

	public static void main(String[] args) throws Exception {
		//FindElementbyLinkPartiallink - <a and <href then by.link and by.partiallink text se chal jayega
		String url = "https://www.google.com/";
		ChromeDriver driver = new ChromeDriver();
		driver.get(url);
		/*
		//driver.findElement(By.linkText("हिन्दी")).click();;
		//FindElementbyPartiallink
		driver.findElement(By.partialLinkText("हि")).click();;
		
		//another example
		driver.get("https://www.amazon.com/");
		Thread.sleep(3000);
		driver.findElement(By.linkText("Sell on Amazon Business")).click();
		driver.findElement(By.partialLinkText("Amazon Business")).click();
		*/
		
		//xpath - means element ki location batana
		//type 1)Absolute - / represent the next value
		//Absolute - /html/body/div/div/form/div/div/div/div/div/textarea
		//jb sirf tagname ho humare pass search krne k liye then we can use xpath(Absolute)
		
		//2) Relative - // reprensent any value
		//  likhane ka tarika =  //tagname[@attributename='attributevalue']
		
	WebElement searchbar =	driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
	searchbar.sendKeys("mobile");
	searchbar.sendKeys(Keys.ENTER);
	//WebElement flipkart =	driver.findElement(By.xpath("//h3[.='Flipkart']"));
	//flipkart.click();
	//searchbar.click();
	}

}
