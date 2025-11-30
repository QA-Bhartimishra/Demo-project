package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElement {

	public static void main(String[] args) throws InterruptedException {
		//findElement through((by ID) - single element  - set format(unique vlue)
		ChromeDriver driver = new ChromeDriver();
		String url2 = "https://www.facebook.com/";
		driver.get(url2);
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());;
		System.out.println(driver.getWindowHandle());
	WebElement email = driver.findElement(By.id("email"));
	email.click();
	email.sendKeys("lavkush@gmail.com");
	Thread.sleep(2000);
	
	//findElement through((by NAME) - single element  - set format(unique vlue)
	WebElement password = driver.findElement(By.name("pass"));
	password.click();
	password.sendKeys("lavkush123");
	Thread.sleep(2000);
	//for login button
	WebElement loginbutton = driver.findElement(By.name("login"));
	loginbutton.click();
	Thread.sleep(2000);
	
		
		//Thread.sleep(3000);
		//driver.close();
		
		
		
	}

}
