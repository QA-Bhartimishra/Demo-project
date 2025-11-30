package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleFileUploadPopup {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement choosefile = driver.findElement(By.xpath("//input[@id='singleFileInput']"));
		choosefile.sendKeys("C:\\Users\\Recon\\Downloads\\epfo (1).pdf");
        Thread.sleep(2000);
	}

}
