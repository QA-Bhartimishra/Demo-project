package DAY44;

import org.testng.annotations.Test;

public class SignUpTests {

	@Test(priority=1,groups= {"regression"})
	void signUpByEmail() {
		
		System.out.println("This is signup by email.....");
	}
	
	@Test(priority=2,groups= {"regression"})
	void signupByFaceBook() {
		
		System.out.println("This is signup by FaceBook.....");
	}
	
	@Test(priority=3,groups= {"regression"})
	void signupByTwitter() {
		
		System.out.println("This is signup by Twitter.....");
	}
	
	
	
	
	
}
