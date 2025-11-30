package DAY43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {

	@Test
	void testTitle() {
		String exp_title = "opencart";
		String act_title = "opencart";
		/*
		if(exp_title.equals("opencart"))
		{System.out.println("test passed");    //it will work
		Assert.assertTrue(true);}
		else {System.out.println("test failed");
		Assert.assertTrue(false);}
		*/
		
		Assert.assertEquals(exp_title, act_title);    //passed
	}
	
	
	
}
