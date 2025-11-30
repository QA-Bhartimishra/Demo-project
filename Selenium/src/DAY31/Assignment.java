package DAY31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().window().maximize();
		
		WebElement dropdownoption = driver.findElement(By.xpath("//select[@name='country']"));
		  Select option = new Select(dropdownoption);
		
		
		//select one option
	    option.selectByVisibleText("India");
	    
	    //count total no of option
	    List<WebElement> ops = option.getOptions();
	    System.out.println("Total no of options: "+ops.size());
	    
	    //print all the option
	    for(WebElement options:ops)
	    {
	    	System.out.println(options.getText());
	    }
		
		
	}

}
