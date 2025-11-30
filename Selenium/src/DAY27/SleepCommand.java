package DAY27;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SleepCommand {

	public static void main(String[] args) throws Exception {
		//wait commands
		//synchronization problem(speed of your automation script is faster than your application response that will cause synchronixation problem )
		//1)implicit wait  2)explicit wait/fluent wait
		
		//Thread.sleep - java 
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);                 //pause the execution
		
		driver.findElement(By.xpath("//input[@placeholder=\"Username\"]")).sendKeys("Admin");
		
		//if not using thread.sleep then 2 problem occure
		//1)NoSuchElementException - Element is not present on the page,synchronization problem
		//2)ElementNotFoundException - Locator is in-correct
		
		//Advantage - Easy to use
		//disadvantage - a)if the time is not suffitient then u will get exception
		//b) it will wait for maximun timeout.this will reduce the performace script.  c)multiple times
	}

}
