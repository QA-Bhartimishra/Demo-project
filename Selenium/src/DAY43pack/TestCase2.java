package DAY43pack;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestCase2 {
	@Test
	void xyz() {
		System.out.println("this is xyz from tastcase2");
	}
	
    @AfterTest
	void at() {
		System.out.println("this is AfterTest medhod.....");
	}
}
