package SeleniumClass;

import java.net.URL;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindAllLinksINAmazon {
	
		static WebDriver driver;
			public static void main(String[] args) throws Exception {
				driver = new ChromeDriver();
				driver.get("https://www.amazon.com");
				driver.manage().window().maximize();
				Thread.sleep(10000);
				
				
				List<WebElement> alllinks = driver.findElements(By.tagName("a"));
				int linkcount = alllinks.size();
				System.out.println(linkcount);
				
				int count=0;
				for(WebElement link:alllinks) {
					String linkname = link.getDomAttribute("href");
					try {
					URL u1 = new URL(linkname);    //String se URL me convert krenge
					HttpsURLConnection https =(HttpsURLConnection) u1.openConnection();
					https.connect();
					int code = https.getResponseCode();
					
					if(code==200) { //broken links    //if(code==400 or 500) - broken link
						count++;
						System.out.println(count+" "+linkname+"  -->>"+code);
						
					}}catch(Exception e) {
						System.out.println(e+"   "+ "Exception Handled");
					}
				}
			
}
}