package SeleniumClass;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindAllLinksInPage {
static WebDriver driver;
	public static void main(String[] args) throws Exception {
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		List<WebElement> alllinks = driver.findElements(By.tagName("a"));
		int linkcount = alllinks.size();
		System.out.println(linkcount);
		
		int count = 0;
		for(WebElement link:alllinks) {
			String linkName=link.getDomAttribute("href");
				//System.out.println(linkName);	
			
			URL u1= new URL(linkName);
	        HttpsURLConnection https = (HttpsURLConnection) u1.openConnection();
	        int code = https.getResponseCode();
	        if(code==200) {
	        	count++;
	        	System.out.println(count+"  "+linkName);}
	       
				
				
		}
	}

}
