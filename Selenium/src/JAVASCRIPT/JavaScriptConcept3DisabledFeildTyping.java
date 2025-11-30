package JAVASCRIPT;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptConcept3DisabledFeildTyping {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
        driver.get("https://www.testkru.com/Elements/TextFields");
        Thread.sleep(3000);
        driver.manage().window().maximize();
        
        WebElement adisablefieldsearchbar = driver.findElement(By.xpath("//input[@name='disabledField']"));
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].removeAttribute('disabled')", adisablefieldsearchbar);
        Thread.sleep(3000);
        adisablefieldsearchbar.clear();
        Thread.sleep(3000);
        adisablefieldsearchbar.sendKeys("value entered");
        Thread.sleep(3000);
        driver.close();
        
        }

}
