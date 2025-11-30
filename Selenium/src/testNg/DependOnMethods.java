package testNg;


import org.testng.annotations.Test;

import static org.testng.Assert.fail;

import org.testng.annotations.BeforeTest;

public class DependOnMethods {
//@Test default value priority-0,enabled-true,invocationCount=1
	//beforeTest test cases beforeTest k methods  pe hi dependon ho sakti hai.remember this
	
		@Test(dependsOnMethods="lavkush")                  //@test me priority always 0 or method name k according alphabeticaly hoti hai
		public void bharti () {
			System.out.println("Test");}   //this test case skipped cause dependency test case is got failed
		
		@Test (priority=-12)                            
		public void lavkush() throws Exception {
			  throw new Exception ("failed");            //test case failed krne k liye
			  //assert.fail();    //we can use this in place of throws
		} 
		
		
		@Test(priority=-10)                 //jitna jyada minus utni jyada priority
		public void vikash() {
			System.out.println("Before class");} 
		@Test(priority=-1)
			public void aman() {
				System.out.println("Before method");}
		@Test(priority=-5,invocationCount=2)                 //INVOCATIONCOUNT MEANS HOW MANY TIME REAPEAT
				public void akash() {
					System.out.println("Before suite");	}	
				
		
		@BeforeTest(dependsOnMethods="vikashi") 
				public void lav() {
					System.out.println("After Method");}
		@BeforeTest
		
				public void vikashi() {
					System.out.println("After class");}
		
		
		@Test
				public void kush() {
					System.out.println("After test");}
		@Test
				public void akaslin() {
					System.out.println("After suite");}
				
				
	

}
