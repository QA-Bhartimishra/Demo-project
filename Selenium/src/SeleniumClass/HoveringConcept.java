package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HoveringConcept {

	public static void main(String[] args) throws Exception {
		//most important topic 
	    //How to do HoverOver??
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		WebElement continueshopping = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		driver.manage().window().maximize();
		continueshopping.click();		
		WebElement hoverover = driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]"));
		Actions act = new Actions(driver);    //mouse action perform
		act.moveToElement(hoverover).perform();
	    
		/*WebElement returnshover = driver.findElement(By.xpath("//span[.='Returns']"));
		Actions action = new Actions(driver);
		action.moveToElement(returnshover).perform();
		*/
		/*WebElement amazonin = driver.findElement(By.xpath("//a[@aria-label='Amazon.in']"));
		Actions act = new Actions(driver);
		Thread.sleep(3000);
		act.moveToElement(amazonin);*/
		
		
	}

}
