package testNg;

import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.Test;

public class RetryFailedTestCases implements IRetryAnalyzer{
	
	//when test case fail we have to use IRetryAnalyzer so test case run multiple times
	@Test (retryAnalyzer=RetryFailedTestCases.class)   //classname.class
	public void TC1() {
		System.out.println("1");
		Assert.assertEquals(false, true);
	}
	@Test ()
	public void TC2() {
		System.out.println("2");
		
	}
	@Test (retryAnalyzer=RetryFailedTestCases.class)
	public void TC3() {
		System.out.println("3");
		Assert.assertEquals(false, true);
	}
	@Test() 
	public void TC4() {
		System.out.println("4");
		
	}
	@Test() 
	public void TC5() {
		System.out.println("5");
		
	}
	int init=0;
	int count=2;
	
	@Override
	public boolean retry(ITestResult result) {
		if(init<count)
		{
			init++;
			return true;
		}
		return false;
	}
	}
