package DAY27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitDemo {

	public static void main(String[] args) throws Exception {
		//wait commands
		//synchronization problem(speed of your automation script is faster than your application response that will cause synchronixation problem )
		//1)implicit wait  2)explicit wait/fluent wait
		//1)implicit wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));   //maximum 10 sec preferable
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@placeholder=\"Username\"]")).sendKeys("Admin");
		
		driver.close();
		
		//Advantage - a)Easy to use   b)single time/one statement   c)Applicable for all the element
		//d)it will not wait for maximum time if the element is available
		
		//disadvantage - a)if the time is not suffitient then u will get exception
		
	}

}
