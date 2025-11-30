package DAY43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {
  
	@Test
	void test() {
		//we can use any data type for comparision
		//Assert.assertEquals("xyz", "xyz");     //pass
		//Assert.assertEquals("xyz", 123);       //FAILED
		//Assert.assertEquals(324, 123);           //FAILED
		//Assert.assertEquals("abc", 123);           //FAILED
		//Assert.assertEquals("123", 123);           //FAILED
		
		//Assert.assertNotEquals(); 
		//Assert.assertNotEquals("123", 123);     //pass
		//Assert.assertNotEquals(123, 123);       //FAILED
		
		//Assert.assertTrue();
		//Assert.assertTrue(1==1);    //pass
		//Assert.assertTrue(1==2);     //FAILED
		
		//Assert.assertFalse();
		//Assert.assertFalse(true);     //FAILED
		//Assert.assertFalse(false);      //pass
		
		
		//when we want to fail my test medhod then
		//Assert.fail();
		Assert.fail();
		
	}
	
	
	
	
}
