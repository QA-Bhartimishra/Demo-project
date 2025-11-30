package DAY28;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) {
		//getWindowhandle - return the id of current windows
				//getWindowhandles - returns the ids of multiple browser windows
		
        WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));   //maximum 10 sec preferable
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");   //parent window
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();      //child window
		Set<String> windowIDs = driver.getWindowHandles();     //get window id of both parent and child
		/*
		//Approach 1 (we can extract individual ids)
		List<String> windowlist = new ArrayList(windowIDs);
		String parentId = windowlist.get(0);
		String childId = windowlist.get(1);
		//String childId2  = windowlist.get(2);
		
		System.out.println(driver.getTitle());    //OrangeHRM - parent title
		
		//switch to child window
		driver.switchTo().window(childId);
		System.out.println(driver.getTitle()); //Human Resources Management Software | HRMS | OrangeHRM - child title
		
		//switch to parent window
		driver.switchTo().window(parentId);
		System.out.println(driver.getTitle());
		*/
		
		//Approach 2
		for(String winId:windowIDs)
		{
			String title = driver.switchTo().window(winId).getTitle();
			if(title.equals("OrangeHRM"))
			{System.out.println(driver.getCurrentUrl());}
			//some validation on the parent window
			
		}
		
				
				
	}

}
