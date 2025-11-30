package DAY43pack;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestCase1 {
    @Test
	void abc() {
		System.out.println("this is abc from tastcase1");
	}
	
    @BeforeTest
	void bt() {
		System.out.println("this is BeforeTest medhod.....");
	}
	//this is BeforeTest medhod.....
    //this is AfterTest medhod.....
    //this is abc from tastcase1
    //this is xyz from tastcase1
	
	
}
