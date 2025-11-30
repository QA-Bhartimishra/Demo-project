package testNg;


import org.testng.annotations.Test;

public class EnableDisableTestCase {
//@Test default value priority-0,enabled-true,invocationCount=1
	
	//if we put enabled=false then this menthod test case will be skipped
	//eanbles,priority,these are attribute
		@Test  (enabled=false)                  //@test me default priority always 0 or method name k according alphabeticaly hoti hai
		public void bharti () {
			System.out.println("Test");}
		
		@Test                              
		public void lavkush() {
			System.out.println("Before test");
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
				
		@Test
				public void lav() {
					System.out.println("After Method");}
		@Test
				public void vikashi() {
					System.out.println("After class");}
		@Test
				public void kush() {
					System.out.println("After test");}
		@Test
				public void akaslin() {
					System.out.println("After suite");}
				
				
	

}
