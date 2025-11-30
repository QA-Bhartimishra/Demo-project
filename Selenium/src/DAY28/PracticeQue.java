package DAY28;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeQue {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement searchbar = driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']"));
		searchbar.sendKeys("Selenium");
		searchbar.sendKeys(Keys.ENTER);
		
		//Find all result links
		List<WebElement> links = driver.findElements(By.xpath("//div[@id='wikipedia-search-result-link']/a"));
		System.out.println("Total number of links found: "+links.size());
		
		// 🔸 Loop through and click each link
		for(int i=0;i<links.size();i++)         // Re-locate elements each time (DOM may refresh)
		{WebElement currentlink = links.get(i);
		String linktext = currentlink.getText();
		System.out.println((i+1)+"."+linktext);
		
		// Click the link
	    currentlink.click();
	    
	 // --- Handle new tab ---
	    String parent = driver.getWindowHandle();
	    Set<String> allWindows = driver.getWindowHandles();
	    for (String window : allWindows) {
	        if (!window.equals(parent)) {
	            driver.switchTo().window(window);
	            System.out.println("Opened Page Title: " + driver.getTitle());
	            driver.close(); // close new tab
	        }
	    }
	    // Switch back to the main tab
	    driver.switchTo().window(parent);
		}
		
	    /*
		driver.findElement(By.xpath("//a[.='Selenium']")).click();
		driver.findElement(By.xpath("//a[.='Selenium in biology']")).click();
		driver.findElement(By.xpath("//a[.='Selenium (software)']")).click();
		driver.findElement(By.xpath("//a[.='Selenium disulfide']")).click();
		driver.findElement(By.xpath("//a[.='Selenium dioxide']")).click();
		driver.findElement(By.xpath("//a[.='More »']")).click();
		
		Set<String> winID = driver.getWindowHandles();
		
		for(String WindowID:winID)
		{String title = driver.switchTo().window(WindowID).getTitle();
			System.out.println("WindowID: "+WindowID);
			System.out.println("Title: "+title);
			
		if(title.equals("Selenium - Search results - Wikipedia")||title.equals("Selenium dioxide - Wikipedia"))
			{driver.close();
			break;}}
		*/
		
	}

}
