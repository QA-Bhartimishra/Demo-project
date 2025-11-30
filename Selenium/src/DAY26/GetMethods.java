package DAY26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		//get(url)- open the url on the browser
		driver.get("https://www.flipkart.com/");
		
		//getTitle()-return title of the page
		//String title =driver.getTitle();
		//System.out.println(title);
		
		//getCurrentUrl() - return URL of the page
		//String currecturl =driver.getCurrentUrl();
		//System.out.println(currecturl);
		
		//getPageSource() - return source code of the page
		//String pagesource = driver.getPageSource();
		//System.out.println(pagesource);
		
		
		//getWindowHandle() - return ID of the single browser window
		//String windowid = driver.getWindowHandle();
		//System.out.println("Window ID: "+windowid);    //window id keeps changing
		
		Thread.sleep(6000);
		//getWindowHandles() - return ID of the multiple browser window
		WebElement myntra = driver.findElement(By.xpath("//a[@title='Myntra']"));  //this will open new browserwindow
		myntra.click();
        Set<String> windowids = driver.getWindowHandles();
		System.out.println("Windows IDS"+windowids);
		
		
		
	}

}
