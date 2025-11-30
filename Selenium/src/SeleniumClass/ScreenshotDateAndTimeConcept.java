package SeleniumClass;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotDateAndTimeConcept {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		//how to get date and time
		Date d1 = new Date();                     //we can do use d1 directly
		Date d2 = new Date(d1.getTime());
		System.out.println(d2);                   //System.out.printlnd1.getTime());
		String date = d2.toString();              //String date = d1.toString();
		String formatdate = date.replace(":", " ");
		String month = date.substring(4,7);
		//screenshot k tarike takescreenshot is interface
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\Recon\\eclipse-workspace\\Selenium\\src\\SeleniumClass\\Screenshot\\"+formatdate+".png");
		FileHandler.copy(src, destination);
		driver.close();
	}

}
