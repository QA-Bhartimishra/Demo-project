package DAY24;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPath {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		//xpath with single attribute
		/*WebElement searchbar = driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
		searchbar.sendKeys("TShirts");
		searchbar.sendKeys(Keys.ENTER);
		*/
		
		//xpath with multiple attributes
		/*WebElement searchbar = driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More'][@name='q']"));
		searchbar.sendKeys("TShirt");
		searchbar.sendKeys(Keys.ENTER);
		*/
		
		//xpath with 'and' & 'or' operators
		//and - both element should be true
		/*WebElement searchbar = driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More' and @name='q']"));
		searchbar.sendKeys("TShirt");
		searchbar.sendKeys(Keys.ENTER);
		*/
		//or - atleast one element should be true 
		/*WebElement searchbar = driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More' or @name='q']"));
		searchbar.sendKeys("TShirt");
		searchbar.sendKeys(Keys.ENTER);
		*/
		
		//xpath with inner text - text()  - //tagname[text()='value')]
		
		//WebElement product = driver.findElement(By.xpath("//a[text()='Login']"));
		//product.click();
		
		//xpath with (Best of Electronics) print and status
		/*boolean displaystatus = driver.findElement(By.xpath("//div[text()='Best of Electronics']")).isDisplayed();
		System.out.println(displaystatus);
		
		String value = driver.findElement(By.xpath("//div[text()='Best of Electronics']")).getText();
		System.out.println(value);
		*/
		
		//xpath with contains methods - //tagname[contains(@attribute,'value')]
		/*WebElement searchbar = driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]"));
		searchbar.sendKeys("TShirt");
		searchbar.sendKeys(Keys.ENTER);
		*/
		
		//xpath with starts-with - //tagname[starts-with(@attribute,'value')]
		WebElement searchbar = driver.findElement(By.xpath("//input[starts-with(@placeholder,'Search')]"));
		searchbar.sendKeys("TShirt");
		searchbar.sendKeys(Keys.ENTER);
		
		
	}

}
