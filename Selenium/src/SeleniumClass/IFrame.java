package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrame {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		WebElement frame = driver.findElement(By.xpath("//frame[@name='login_page']"));
		driver.switchTo().frame(frame);
		Thread.sleep(2000);
		WebElement usedid = driver.findElement(By.xpath("//input[@name='fldLoginUserId']"));
		usedid.sendKeys("bharti");
		
	}

}
