package testNg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerConcept implements ITestListener{

	
	@Override
	public void onTestSuccess(ITestResult result) {
		try {
		ITestListener.super.onTestSuccess(result);
		
		TakesScreenshot ts = (TakesScreenshot) ListenersConcept2.driver;      //classname.driver(jis class ke driver ko prefer krna hai)
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\Recon\\eclipse-workspace\\Selenium\\ScreenShots\\Passed\\"+result.getClass()+".png");
		
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
		ITestListener.super.onTestFailure(result);
		
			TakesScreenshot ts = (TakesScreenshot) ListenersConcept2.driver;      //classname.driver(jis class ke driver ko prefer krna hai)
			File source = ts.getScreenshotAs(OutputType.FILE);
			File destination = new File("C:\\Users\\Recon\\eclipse-workspace\\Selenium\\ScreenShots\\Failed\\"+result.getClass()+".png");
			
				FileHandler.copy(source, destination);
			} catch (IOException e) {
				
				e.printStackTrace();
			}
	}

	

	
	
	
	
}
