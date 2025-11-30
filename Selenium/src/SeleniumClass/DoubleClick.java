package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		WebElement searchbar = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		Actions act = new Actions(driver);    //mouse action
		//act.contextClick();
		act.doubleClick(searchbar).perform();
		
	}

}
