package SeleniumClass;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class MouseActions {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		WebElement searchbox = driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
		
		searchbox.click();
		Actions act = new Actions(driver);
		act.click(searchbox).perform();
		searchbox.sendKeys(Keys.ARROW_DOWN);
		searchbox.sendKeys(Keys.ARROW_DOWN);
		searchbox.sendKeys(Keys.ARROW_DOWN);
		searchbox.sendKeys(Keys.ARROW_DOWN);
		//searchbox.sendKeys(Keys.ENTER);   //OR
		act.click().perform();
		//act.contextClick();     - right click krne k liye use krenge
		//act.doubleClick(searchbox); - double click krnek liye use krne k liye
		//maximize krne ka tarika.
				//driver.manage().window().maximize();
				//manimize krne ka tarika.
				//driver.manage().window().minimize();
	
	}

}
