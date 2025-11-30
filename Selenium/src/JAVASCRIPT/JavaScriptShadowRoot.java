package JAVASCRIPT;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptShadowRoot {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
        driver.get("https://www.airindia.com/");
        Thread.sleep(3000);
        driver.manage().window().maximize();
        
        WebElement accept  = driver.findElement(By.xpath("(//button[.='Accept All'])[1]"));        
        accept.click();
        
        //shadowroot parent webelement - always go to the parent of shadowroot
        WebElement parentofshadowroot = driver.findElement(By.xpath("//ai-radio-group[@class='hydrated']"));
        //always find shadowroot element with css selector remember this
        WebElement oneway = parentofshadowroot.getShadowRoot().findElement(By.cssSelector("#radio0"));
        oneway.click();
        Thread.sleep(5000);
        /*JavascriptExecutor js = (JavascriptExecutor) driver;
        String path = "document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div:nth-child(1) > div > div > ai-radio-group').shadowRoot.querySelector('div > div:nth-child(1)')";
       WebElement oneway = (WebElement) js.executeScript(path);
       oneway.click();
       Thread.sleep(5000);*/
        driver.close();
        }

}
