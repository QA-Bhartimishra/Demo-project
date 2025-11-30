package DAY43pack;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TestCase3 {

	@Test
	void pqr() {
		System.out.println("this is pqr from c3...");
	}
	
	@BeforeSuite
	void bs() {
		System.out.println("This is BeforeSuit method....");
	}
	
	@AfterSuite
	void as() {
		System.out.println("This is AfterSuit method....");
	}
}
