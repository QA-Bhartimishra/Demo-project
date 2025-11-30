package SeleniumClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class useCaseUsingSnaffle {

	public static void main(String[] args) throws InterruptedException {
		//multiple product order kr sakte hai ????
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.snaffle.com.au/");
		System.out.println(driver.getTitle());
		Thread.sleep(12000);
		WebElement crossbutton = driver.findElement(By.xpath("//button[@title='Close']"));
		crossbutton.click();
		driver.manage().window().maximize();
		
		/*List<WebElement> product = driver.findElements(By.xpath("//a[.='Apple iPhone 16 Pro 128GB - Natural Titanium']"));
		product.iterator();
		for(WebElement products:product)
		{products.click();
		Thread.sleep(3000);
		WebElement addToCart = driver.findElement(By.xpath("//span[.='Add to cart']"));
		addToCart.click();
		Thread.sleep(3000);}*/
		//xpath indexing
		
		
		
		WebElement buds = driver.findElement(By.xpath("//a[contains(text(),'Samsung Galaxy Buds 3')]"));
		buds.click();
		Thread.sleep(3000);
		WebElement cartbutton = driver.findElement(By.xpath("//span[.='Add to cart']"));
		cartbutton.click();
		Thread.sleep(3000);
		WebElement snaffle = driver.findElement(By.xpath("(//a[@class='nuxt-link-active'])[1]"));
		snaffle.click();
		Thread.sleep(3000);
		WebElement PlayStation = driver.findElement(By.xpath("(//a[.='PS5 PlayStation Portal Remote Player'])[1]"));
		PlayStation.click();
		WebElement cartbutton1 = driver.findElement(By.xpath("//span[.='Add to cart']"));
		cartbutton1.click();
		Thread.sleep(3000);
		snaffle.click();
		
		WebElement cart = driver.findElement(By.xpath("//span[@class='cart-total']"));
		cart.click();
		WebElement snaffleit = driver.findElement(By.xpath("//button[.='Snaffle it']]"));
		snaffleit.click();
		//WebElement applephone = driver.findElement(By.xpath("//a[contains(text(),'Apple iPhone 16 Pro 128GB')]"));
		//applephone.click();
		//cartbutton.click();
		
		//WebElement headphone = driver.findElement(By.xpath("//a[contains(text(),'Beats Solo 4 Wireless')]"));
		//headphone.click();
		//WebElement xbox = driver.findElement(By.xpath("//a[contains(text(),'Xbox Series X 2TB ')]"));
		//xbox.click();
		
		//WebElement keepshopping = driver.findElement(By.xpath("//a[.='Keep Shopping']"));
		//keepshopping.click();
		
		/*
		WebElement ViewProduct = driver.findElement(By.xpath("//span[.='View Product']"));
		ViewProduct.click();
		*/
	}

}
