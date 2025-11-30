package Day42TestNG;

import org.testng.annotations.Test;

/*Test cases
 * 1)open app
 * 2)LogIn
 * 3)LogOut
 */
public class FirstTestCase {
	//importanat points 
	//1)Test Ng execute test methods based on alphabetical order.
	
	//-5 -4 -3 -2 -1 0 1 2 3 4 5
    @Test(priority=1)
	void openapp() {
		System.out.println("Opening Application.....");
	}
    
    @Test(priority=2)
    void login() {
    	System.out.println("Login to Application.....");
    }
    
    @Test(priority=3)
    void logout() {
    	System.out.println("Logout from Application.....");
    }
    
}
