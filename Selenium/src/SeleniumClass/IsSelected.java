package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/is-selected/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		WebElement checkbox = driver.findElement(By.id("vehicle2"));
		checkbox.click();
		if(checkbox.isSelected()) {System.out.println("Yes");}
		else {System.out.println("No");}
		
	}

}
