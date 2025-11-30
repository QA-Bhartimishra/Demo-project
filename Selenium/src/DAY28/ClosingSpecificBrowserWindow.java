package DAY28;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificBrowserWindow {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));   //maximum 10 sec preferable
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");   //parent window
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();      //child window
		Set<String> windowIDs = driver.getWindowHandles();     //get window id of both parent and child
		
		for(String winid:windowIDs)
		{String title = driver.switchTo().window(winid).getTitle();
		System.out.println(title);
		
		if(title.equals("OrangeHRM"))
		{driver.close();}
		}
		
	}

}
