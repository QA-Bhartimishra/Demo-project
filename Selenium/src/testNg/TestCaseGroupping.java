package testNg;

import org.testng.annotations.Test;

public class TestCaseGroupping {
	@Test (groups= {"smoke","Regression","System Testing"})
	public void TC1() {
		System.out.println("smoke Regression System Testing");
		
	}
	@Test (groups= {"smoke","Regression"})
	public void TC2() {
		System.out.println("smoke Regression Testing");
		
	}
	@Test (groups= {"smoke"})
	public void TC3() {
		System.out.println("smoke Testing");
		
	}
	@Test(groups= {"Regression"}) 
	public void TC4() {
		System.out.println("Regression Testing");
		
	}
	@Test(groups= {"System Testing"}) 
	public void TC5() {
		System.out.println("System Testing");
		
	}
	}
