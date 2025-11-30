package DAY43;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/* 1)login  --- @BeforeMethod
 * 2)Search---@Test
 * 3)LogOut ---@AfterMethod
 * 4)login
 * 5)Adv Search---@Test
 * 6)LogOut
 */

public class AnnotationsDemo1 {

	@BeforeMethod
	void login() {
		System.out.println("This is login");
	}
	@Test(priority=1)
	void Search() {
		System.out.println("This is Search");
	}
	@Test(priority=2)
	void AdvanceSearch() {
		System.out.println("This is adv search");
	}
	@AfterMethod
	void logout() {
		System.out.println("This is logout");
	}
	
		
}
