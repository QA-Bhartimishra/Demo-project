package testNg;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IntroOfTestNg {
	//Test NG(Next Generation) ANNUTATION - why required -we can generate report from test ng,test ki priority dene k liye test ng
	//selenium me test ki priority set nhi kr sakte,then we can run multiple test cases in single(same) time 
	//cross browser,paraller test cases ,suite
    /*@Before suite
     * @Before test
     * @Before class
     * @Before method
     * @Test
     * @After suite
     * @After test
     * @After class
     * @After method
     */
	
	@Test 
	public void m1 () {
		System.out.println("Test");
	}
	
	@BeforeTest
	public void m2() {
		System.out.println("Before test");
	}
	
}
