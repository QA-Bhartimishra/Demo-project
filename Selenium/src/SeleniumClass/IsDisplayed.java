package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayed {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		WebElement fname = driver.findElement(By.id("fname"));
		//fname.sendKeys("Bharti");
		if(fname.isDisplayed()) {System.out.println("true");
		fname.sendKeys("Bharti");}
		else {System.out.println("false");}
		
	}

}
