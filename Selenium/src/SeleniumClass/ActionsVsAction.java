package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsVsAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		WebElement searchbox = driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
		
		searchbox.click();
		Actions act = new Actions(driver);     //jb actions me multiple actions perform krte hai tb action me ishe bulid krna pdega then perform
		act.click(searchbox).doubleClick().moveToElement(searchbox);
		Action a = act.build();
		a.perform();

	}

}
