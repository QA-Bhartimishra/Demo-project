package SeleniumClass;

import java.io.File;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotConcept {

	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		
		//screenshot k tarike takescreenshot is interface
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		//File destination = new File("C:\\Users\\Recon\\eclipse-workspace\\Selenium\\src\\SeleniumClass\\Screenshot\\test.png");
		File destination = new File("C:\\Users\\Recon\\eclipse-workspace\\Selenium\\src\\SeleniumClass\\Screenshot\\"+Math.random()+".png");
		FileHandler.copy(src,destination);
		
		
		
	}

}
