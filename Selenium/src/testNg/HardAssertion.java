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

public class HardAssertion {
    //HardAssert keyword from testng itself  - agr condition fail huyi to ye aage ka code nhi chalne dega 
	//Assert.assertEquals(actual,expected);
	List<String> dd;
	
	WebDriver driver = new ChromeDriver();
	@Test
	public void HardAssertion() {
		Assert.assertEquals(true, false);
		System.out.println("hello");
	}


	@Test
	public void HardAssertion3() throws Exception {
		
		
		driver.get("https://www.flipkart.com/");
		String actual = driver.getCurrentUrl();
		String expected = "https://www.flipkart.com/";
		Assert.assertEquals(actual, expected);
		
		//2nd step
		/*System.out.println("clicking view all");
		Thread.sleep(3000);
		WebElement ele=driver.findElement(By.xpath("(//a[@title='Cart'])[1]"));
		ele.click();*/
		

        List<WebElement> lists = driver.findElements(By.xpath("//div[@class='_3sdu8W emupdz']//a//span"));
        Iterator<WebElement>  it =lists.iterator();
        while(it.hasNext()) {
        	WebElement  aa = it.next();
        	String text = aa.getText();
        dd.add(text);}
        
        List<String> list = Arrays.asList("Minutes","Mobiles & Tablets","Fashion","Electronics","Home & Furniture");
        Assert.assertEquals(dd, list);
	}
	
	}
