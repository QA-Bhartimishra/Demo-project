package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Static.html");
		driver.manage().window().maximize();
        WebElement dragelement = driver.findElement(By.cssSelector("img#node"));    //jo image move karana hai
        WebElement droparea = driver.findElement(By.cssSelector("div#droparea"));     //jaha image drop(area) krna hai
		
		Actions act = new Actions(driver);
		act.dragAndDrop(dragelement, droparea).perform();
		
		
		//Thread.sleep(3000);
	}
}
