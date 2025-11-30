package DAY44;

import org.testng.annotations.Test;

import graphql.Assert;

public class DependencyMethods {
    
	@Test(priority=1)
	void openapp() {
		Assert.assertTrue(true);
		
	}
	
	@Test(priority=2,dependsOnMethods= {"openapp"})
	void login() {
		Assert.assertTrue(true);        //if is is failed then deependent methods will skip for saving the time
		
	}
	
	@Test(priority=3,dependsOnMethods= {"login"})
	void search() {
		Assert.assertTrue(false);
		
	}
	
	@Test(priority=4,dependsOnMethods= {"login","search"})   
	void advsearch() {                    //both dependent method should pass otherwise this method will skip
		Assert.assertTrue(true);
		
	}
	
	@Test(priority=5,dependsOnMethods= {"login"})
	void logout() {
		Assert.assertTrue(true);
	}
	
}
