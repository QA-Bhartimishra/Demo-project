package DAY43;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AllAnnotationsDemo {

	
	@BeforeSuite
	void bs() {
		System.out.println("This is BeforeSuit method....");
	}
	
	@AfterSuite
	void as() {
		System.out.println("This is AfterSuit method....");
	}
	
	@BeforeTest
	void bt() {
		System.out.println("this is BeforeTest medhod.....");
	}
	
	 @AfterTest
		void at() {
			System.out.println("this is AfterTest medhod.....");
		}
	 
	 @BeforeClass
		void bc() {
			System.out.println("This is Before Class......");
		}
		
		@AfterClass
		void ac() {
			System.out.println("This is After Class......");
		}
		@BeforeMethod
		void bm() {
			System.out.println("This is Before Method......");
		}
		
		@AfterMethod
		void am() {
			System.out.println("This is After Method......");
		}
		
		@Test(priority=1)
		void TestMethod1() {
			System.out.println("This is Test Method1......");
		}
		@Test(priority=2)
		void TestMethod2() {
			System.out.println("This is Test Method2......");}
}

