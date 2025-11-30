package DAY32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch_AutoSuggestionDropDown {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("Selenium");     //search Box
		Thread.sleep(3000);
		
		//in autosuggestion xpath is most important thing
		//each li is nothing but list item so each li tag is representing one item
		//so fisrt we have to find the parent element of all the Li items 
		
		//we have to find tthe parent of all the sugeestion list then find the element of first of the option element 

       List<WebElement> list = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
       System.out.println("No. of Autosuggestions: "+list.size());
       
       for(WebElement lists:list)
       {System.out.println(lists.getText());}
      
       for (WebElement suggestion : list) {
           if (suggestion.getText().equalsIgnoreCase("selenium webdriver")) {
               suggestion.click();
               break;}}
	
		
}
}