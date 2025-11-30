import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class test1 {
	WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
    }

    @Test(priority = 1)
    public void verifyHomePageTitle() {
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("Amazon"), "❌ Homepage title does not match!");
        System.out.println("✅ Homepage loaded successfully!");
    }

    @Test(priority = 2)
    public void verifySearchFunctionality() throws InterruptedException {
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("iPhone 15");
        searchBox.submit();

        Thread.sleep(2000);
        Assert.assertTrue(driver.getTitle().contains("iPhone"), "❌ Search not working!");
        System.out.println("✅ Search functionality verified!");
    }

    @Test(priority = 3)
    public void verifyAddToCart() throws InterruptedException {
        // Step 1: Search for product
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iPhone 15", Keys.ENTER);
        Thread.sleep(3000);

        // Step 2: Click on the first product
        WebElement product = driver.findElement(By.xpath("(//span[.='Apple iPhone 15 (128 GB) - Black'])[1]"));
        product.click();
        Thread.sleep(3000);
        
        // Step 3: Handle tab switch safely
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        if (tabs.size() > 1) {
            driver.switchTo().window(tabs.get(1)); // new tab
        } else {
            System.out.println("⚠️ Product opened in the same tab.");
        }

        // Step 4: Wait for Add to Cart button
        Thread.sleep(5000);
        WebElement addToCart = driver.findElement(By.id("add-to-cart-button"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCart);
        Thread.sleep(2000);

        // Step 5: Click the button safely
        try {
            addToCart.click();
            System.out.println("✅ Clicked Add to Cart normally");
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCart);
            System.out.println("⚠️ Normal click failed — used JavaScript click");
        }

        // Step 6: Verify it was added
        Thread.sleep(4000);
        boolean added = driver.getPageSource().contains("Added to Cart")
                || driver.getTitle().contains("Cart");

        Assert.assertTrue(added, "❌ Product not added to cart!");
        System.out.println("✅ Product added to cart successfully!");
    }


    @AfterMethod
    public void tearDown() {
       driver.quit();
    }
    
    //another way to handle continue button in amazon home page
/*try {
    WebElement continueButton = driver.findElement(By.xpath("//button[.='Continue shopping']"));
    continueButton.click();
    System.out.println("Clicked on Continue Shopping button");
} catch (Exception e) {
    System.out.println("No Continue Shopping button found, moving on...");
}*/

	
}
