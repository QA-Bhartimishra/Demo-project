package testNg;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
    //SoftAssert keyword from testng itself  - agr condition fail huyi to ye aage ka code nhi chalne dega 
	//Assert.assertEquals(actual,expected);
	
	public void TC() {
	WebDriver driver = new ChromeDriver();
	SoftAssert ss = new SoftAssert();
	ss.assertEquals(false,true);
	System.out.println("softassert");
	ss.assertEquals(true,true);
	System.out.println("softassert");
	ss.assertEquals(10,10);
	System.out.println("softassert");
	ss.assertAll();         //compulsory in soft assertion
	}
	
	}
