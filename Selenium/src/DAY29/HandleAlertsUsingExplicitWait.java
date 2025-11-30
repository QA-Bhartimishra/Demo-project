package DAY29;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAlertsUsingExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		//Handle Alert without using switchTo().alert();
		//Handle Alert with using Explicit Wait ;
		WebDriver driver = new ChromeDriver();
		//Explicit Wait (Declaration)
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//button[.='Click for JS Alert']")).click();
        Thread.sleep(5000);
		
		//explicit wait use
        Alert myalert = mywait.until(ExpectedConditions.alertIsPresent());    //capture alert
        System.out.println(myalert.getText());
        myalert.accept();
	}

}
