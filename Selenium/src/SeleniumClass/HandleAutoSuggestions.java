package SeleniumClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAutoSuggestions {
	
	ChromeDriver driver;
	public static void main(String[] args) throws Exception {
		HandleAutoSuggestions mm = new HandleAutoSuggestions();
		mm.openBrowser();
		mm.enterKeywordInSearchbar("shoes");
		mm.handleAutoSuggestion();
		
		
	}
        public void openBrowser() throws Exception {
           driver = new ChromeDriver();       //constructor
              driver.get("https://www.google.com/");
              driver.manage().window().maximize();
                Thread.sleep(3000);
             }
        public void enterKeywordInSearchbar(String searchKeyword) throws Exception {
        	WebElement ele = driver.findElement(By.id("APjFqb"));
        	ele.sendKeys(searchKeyword);
        	Thread.sleep(2000);
        }
        public void handleAutoSuggestion() throws Exception{
        	List<WebElement> suggestion= driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
        	int size = suggestion.size();
        	System.out.println(size);
        	if(size==10)
        	{System.out.println("TestCase Pass");}
        	else {System.out.println("Testcase Fail");}
        	Thread.sleep(3000);
        	WebElement forth = suggestion.get(3);
        	forth.click();
        
        	
        }
        
        
        
}