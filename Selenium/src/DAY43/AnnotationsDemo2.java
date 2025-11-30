package DAY43;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/* 1)login  --- @BeforeClass
 * 2)Search---@Test
 * 3)Adv Search---@Test
 * 4)LogOut ---@AfterClass
 */

public class AnnotationsDemo2 {

	@BeforeClass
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
	@AfterClass
	void logout() {
		System.out.println("This is logout");
	}
	
		
}
