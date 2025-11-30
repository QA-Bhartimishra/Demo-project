package DAY31;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootStrapDropDown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		
		//select single option from dropdown
		driver.findElement(By.xpath("(//div[@class=' css-1uccc91-singleValue'])[1]")).click();
		
		
	}

}
