package testNg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IntroOfTestNg2 {
	//Test NG(Next Generation) ANNUTATION - why required -we can generate report from test ng,test ki priority dene k liye test ng
	//selenium me test ki priority set nhi kr sakte,then we can rum multiple test cases in single(same) time 
	//cross browser,paraller test cases ,suite
    /*@BeforeSuite
     * @BeforeTest
     * @BeforeClass
     * @BeforeMethod
     * @Test
     * @AfterSuite
     * @AfterTest
     * @AfterClass
     * @AfterMethod
     */
	
	@Test 
	public void bharti () {
		System.out.println("Test");
	}
	
	@BeforeTest
	public void lavkush() {
		System.out.println("Before test");
	}
	@BeforeClass
	public void vikash() {
		System.out.println("Before class");}
	@BeforeMethod
		public void aman() {
			System.out.println("Before method");}
	@BeforeSuite
			public void akash() {
				System.out.println("Before suite");	}	
			
			@AfterMethod
			public void lav() {
				System.out.println("After Method");}
			@AfterClass
			public void vikashi() {
				System.out.println("After class");}
			@AfterTest
			public void kush() {
				System.out.println("After test");}
			@AfterSuite
			public void akaslin() {
				System.out.println("After suite");}
			
			
}
