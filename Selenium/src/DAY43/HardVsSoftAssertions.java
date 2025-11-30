package DAY43;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {

	
	@Test
	void test_hardassertions() {
		System.out.println("testing....");
		System.out.println("testing....");
		
		Assert.assertEquals(1, 2);     //hard assertion//if this is false then next statement will not execute
		
		System.out.println("testing....");
		System.out.println("testing....");
	}
	
	@Test
	void test_softassertions() {
		System.out.println("testing....");
		System.out.println("testing....");
		
		SoftAssert sa =  new SoftAssert();    //soft assertion
		sa.assertEquals(1, 1);   
		
		System.out.println("testing....");
		System.out.println("testing....");
	
		sa.assertAll();       //mandatory
	
	}
}
