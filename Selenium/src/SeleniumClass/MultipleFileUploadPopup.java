package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleFileUploadPopup {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement choosefile = driver.findElement(By.xpath("//input[@id='multipleFilesInput']"));
		choosefile.sendKeys("C:\\Users\\Recon\\Downloads\\UserManual_JointDeclaration_member.pdf \n C:\\Users\\Recon\\Downloads\\epfo (1).pdf \n C:\\Users\\Recon\\Downloads\\epfo (2).pdf");
        Thread.sleep(2000);
        
        //file name diveded by \n 
	}

}
