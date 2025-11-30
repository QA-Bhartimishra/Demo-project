package testNg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BeforeAndAfterMethodConcept {

	@BeforeMethod()                            //before method - method name alag hai to before methode->test1-->after method
	public void login() {
		System.out.println("login");
	}
    @AfterMethod()
    public void logout() {
    	System.out.println("logout");
    }
    @Test
    public void clickonHomeButton() {
    	System.out.println("clickonHomeButton");
    }
    @Test
    public void clickOnNotificationButton() {
    	System.out.println("clickOnNotificationButton");
    	//OUTPUT
    	/*login
         clickOnNotificationButton
          logout
          login
          clickonHomeButton
          logout*/
    	
    	//@beforeTest and @AfterTest - then output is 
    	/*login
         clickonHomeButton
          clickOnNotificationButton
         logout*/
    }
}
