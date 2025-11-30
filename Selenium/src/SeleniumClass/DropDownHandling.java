package SeleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandling {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		WebElement continueshopping = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		driver.manage().window().maximize();
		continueshopping.click();
		WebElement DropDown = driver.findElement(By.cssSelector("select#searchDropdownBox"));
		Select sel = new Select(DropDown);
		
		
		//Way to 3 handle DropDown- 1)By Value  2)By visible text   3)By indexing
		
		//1)By Value   ////select[@id='searchDropdownBox']//option
		sel.selectByValue("search-alias=fashion");
		
		//2)By visible text
		//sel.selectByVisibleText("Audible Audiobooks");
		
		//3)By indexing
		//sel.selectByIndex(9);
		
		
		
		
		
		
		
		
		
	}

}
