import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;



public class test4 {

	WebDriver driver;
	
	
	@BeforeMethod
	public void setup() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		System.out.println("✅ Browser launched and navigated to Amazon.in");
		driver.manage().window().maximize();
		List<WebElement> continuebutton = driver.findElements(By.xpath("//button[.='Continue shopping']"));
		if (continuebutton.size() > 0) {         //We check if size > 0 (means button is present)
		    driver.findElement(By.xpath("//button[.='Continue shopping']")).click();
		    System.out.println("Clicked Continue Shopping button");
		} else {
		    System.out.println("No Continue button, continuing...");
		}  // Do nothing / ignore 
	}
	@AfterMethod
	public void teardown() {
		//driver.close();
		 driver.quit();	
		 //System.out.println("Browser closed after test");
	}
	

	// TC001 - Verify homepage load
	@Test(priority=1)
	public void verifyHomePageload() throws InterruptedException {
		String title = driver.getTitle();
		System.out.println("title: "+title);
		Assert.assertTrue(title.contains("Amazon"), "Amazon homepage did not load correctly");
		System.out.println("Homepage loaded succesfully");
		Thread.sleep(2000);
	}
	
	   // TC002 - Verify homepage title
	@Test(priority=2)
	public void verifyHomePageTitle() throws InterruptedException {
		String title = driver.getTitle();
		Assert.assertTrue(title.contains("Shopping site in India"), "Title not matching");
		System.out.println("Homepage title verified:"+title);
		Thread.sleep(2000);}
	    
		
		   // TC003 - Verify Amazon logo redirects to homepage
		@Test(priority=3)
		public void verifyLogoRedirectsHome() throws InterruptedException {
			WebElement logo = driver.findElement(By.id("nav-logo-sprites"));
			logo.click();
			Thread.sleep(2000);
			String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue(currentUrl.contains("amazon.in"), "Logo not redirecting to homepage");
			 System.out.println("Logo redirects to homepage");
		}
	
	      // TC004 - Verify search bar works
	@Test(priority=4)
	public void verifySearchBar() throws InterruptedException {
		WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
		searchbar.sendKeys("iphone");
		searchbar.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		Assert.assertTrue(driver.getTitle().contains("iphone"), "searchbar not working properly");
		System.out.println("Searchbar working properly - verified");
	}
	
	  // TC005 - Verify search suggestions,dependsOnMethods="verifySearchBar")
	   public void verifySearchSuggetions() throws InterruptedException {
		  WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
			searchbar.sendKeys("iphone");
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
			WebElement suggetionslist = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='nav-flyout-searchAjax']")));
          Assert.assertTrue(suggetionslist.isDisplayed(), " Suggestions not appearing");
		   System.out.println("Search suggestions displayed correctly");
	   }
	
	
	// TC006 – Verify language change feature
	@Test(priority=6)
	public void verifyLanguageChange() throws InterruptedException {
		WebElement languageButton = driver.findElement(By.xpath("//div[@id='icp-nav-flyout']"));
		languageButton.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[.='HI']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		Thread.sleep(2000);
		
		//WebElement updatedlanguageButton = driver.findElement(By.xpath("//div[@id='icp-nav-flyout']"));
		//String buttonText = updatedlanguageButton.getText();
		//System.out.println(buttonText);
		//Thread.sleep(2000);
		//Assert.assertTrue(buttonText.contains("HI"), "Language did not change");
		//System.out.println("Language changed to Hindi successfully");
		
		Assert.assertTrue(driver.getPageSource().contains("HI"), "Language did not change");
		System.out.println("Language changed to Hindi successfully");
		Thread.sleep(5000);
		} 
	
	   // TC007 – Verify Sign-In link opens login page
	   @Test(priority = 7)
	   public void verifySignInPageOpens() throws InterruptedException {

		   WebElement signin = driver.findElement(By.id("nav-link-accountList"));
		   signin.click();
		   Thread.sleep(2000);
		   Assert.assertTrue(driver.getCurrentUrl().contains("signin"), "Sign-In page not opened");
		   System.out.println("Sign-In page opened successfully");
		   } 
	  	
	   /*
	    // TC008 – Verify login with valid credentials
	     @Test(priority = 8)
	     public void verifyValidLogin()throws InterruptedException {
			   
	    	 WebElement signin = driver.findElement(By.id("nav-link-accountList"));
			   signin.click();
			   Thread.sleep(2000);
			   driver.findElement(By.name("email")).sendKeys("bhartimishra1706@gmail.com");
	    	   driver.findElement(By.xpath("//input[@type='submit']")).click();
	    	   driver.findElement(By.name("password")).sendKeys("bharti@1706");
	    	   driver.findElement(By.id("signInSubmit")).click();
	    	   Thread.sleep(4000);
	    	   
	    	   //WebElement updatedsignin = driver.findElement(By.id("nav-link-accountList"));
	    	   //String neww = updatedsignin.getText();
	    	  //Assert.assertTrue(neww.contains("Hello"), "Login not successful");
	    	  //System.out.println("Valid login verified");
	    	   
	    	   Assert.assertTrue(driver.getPageSource().contains("Hello"), "Login not successful");
	    	   System.out.println("Valid login verified");	   
	            } 
	
	          
	          // TC009 – Verify login with invalid credentials  - not solved
	           @Test(priority = 9)
	           public void verifyInvalidLogin() throws InterruptedException {
	        	   WebElement signin = driver.findElement(By.id("nav-link-accountList"));
	    		   signin.click();
	    		   Thread.sleep(2000);
				   driver.findElement(By.name("email")).sendKeys("bhartimishra@gmail.com");
		    	   driver.findElement(By.xpath("//input[@type='submit']")).click();
		    	   driver.findElement(By.name("password")).sendKeys("bharti@123");
		    	   driver.findElement(By.id("signInSubmit")).click();
		    	   Thread.sleep(4000); 
		    	   
		    	   Assert.assertTrue(driver.getPageSource().contains("Your password is incorrect"), "Error message not shown");
		    	   System.out.println("Invalid login verified with error message");
	               }*/
	           
	          
	        //TC010 – Verify cart icon visibility
	           @Test(priority = 10)
	           public void verifyCartIconVisible() {
	               WebElement cartIcon = driver.findElement(By.id("nav-cart"));
	               Assert.assertTrue(cartIcon.isDisplayed(), " Cart icon not visible");
	               System.out.println("Cart icon is visible on homepage");
	           }
	
	
	    // TC011 – Verify empty cart message
	       @Test(priority = 11,dependsOnMethods = "verifyCartIconVisible")
	      public void verifyEmptyCartMessage() {
	    	   WebElement cartIcon = driver.findElement(By.id("nav-cart"));
	    	   cartIcon.click();
	    	   Assert.assertTrue(driver.getPageSource().contains("Your Amazon Cart is empty"), "Empty cart message not displayed");
	           System.out.println("Empty cart message verified");
	       } 
	       
	
	   // TC012 – Verify search after login
	      @Test(priority = 12)
	      public void verifySearchAfterLogin() throws InterruptedException{
	    	  
	    	   WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
	    	   searchbar.clear();
	   		  searchbar.sendKeys("iphone");
	   		  searchbar.sendKeys(Keys.ENTER);
	   		  Thread.sleep(2000);
	   		  Assert.assertTrue(driver.getTitle().contains("iphone"), "Search not working after login");
	   		  System.out.println("Search after login verified");
	      } 
	
	
	      // TC013 – Verify product details page
	      @Test(priority = 13)
	      public void verifyProductDetailsPage() throws InterruptedException {
	    	  WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
	    	   searchbar.clear();
	   		  searchbar.sendKeys("iphone");
	   		  searchbar.sendKeys(Keys.ENTER);
	   		 Thread.sleep(3000);
	    	  driver.findElement(By.xpath("(//span[.='Apple iPhone 15 (128 GB) - Black'])[1]")).click();
	    	  Thread.sleep(2000);
	    	
              String title = driver.getTitle();
              System.out.println("title: "+title);
             Assert.assertTrue(title.contains("iphone"), "Product page title mismatch");
             System.out.println("Product details page opened successfully");
	      }
	
	
	       // TC014 – Verify product opens in new tab
	       @Test(priority = 14)
	       public void verifyProductOpensInNewTab() throws InterruptedException {
	    	   WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
	    	   searchbar.clear();
	   		  searchbar.sendKeys("iphone");
	   		  searchbar.sendKeys(Keys.ENTER);
	    	  driver.findElement(By.xpath("(//span[.='Apple iPhone 15 (128 GB) - Black'])[1]")).click();
	    	  Thread.sleep(2000);
	    	
                 Set<String> windows = driver.getWindowHandles();
                // set to list conversion
	           List<String> tabs = new ArrayList<String>(windows);
	          int tabssize =  tabs.size();
	          System.out.println("Tabssize: "+tabssize);
	         
	           String parentwind = tabs.get(0);
	           String childwind =tabs.get(1);
	           
	          driver.switchTo().window(childwind);
	          Thread.sleep(2000);
	          Assert.assertTrue(driver.getCurrentUrl().contains("dp"), "Product page did not open in new tab");
	          System.out.println("Product opened in new tab successfully");
	          driver.switchTo().window(childwind).close();
	          driver.switchTo().window(parentwind);
	       } 
	
	
	// TC015 – Verify Add to Cart button visibility
	     @Test(priority = 15)
	          public void verifyAddToCartButtonVisibility() throws InterruptedException {
        WebElement searchbox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchbox.click();
		searchbox.sendKeys("shoes for women");
		searchbox.sendKeys(Keys.ENTER);
		
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	WebElement product = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("//span[.='Women Casual Sneakers Shoes CNV6053']")));
	    product.click();
      Set<String> handle = driver.getWindowHandles();
      Iterator<String> window =handle.iterator();
      String pwin = window.next();
      String cwin = window.next();
      driver.switchTo().window(cwin);
      Thread.sleep(3000);
	WebElement addtoCart = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
    Assert.assertTrue(addtoCart.isDisplayed(), "Add to Cart button not visible");
    System.out.println("Add to Cart button is visible and ready to click");
}
	        	 
	
	// TC016 – Verify product added to cart
	@Test(priority = 16)
	public void verifyProductAddedToCart() throws InterruptedException {
		 WebElement searchbox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
			searchbox.click();
			searchbox.sendKeys("shoes for women");
			searchbox.sendKeys(Keys.ENTER);
			
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement product = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//span[.='Women Casual Sneakers Shoes CNV6053']")));
		    product.click();
	      Set<String> handle = driver.getWindowHandles();
	      Iterator<String> window =handle.iterator();
	      String pwin = window.next();
	      String cwin = window.next();
	      driver.switchTo().window(cwin);
		WebElement addtoCart = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));

	     addtoCart.click();
	Assert.assertTrue(driver.getPageSource().contains("Added to Cart"), " Product not added to cart");
    System.out.println("Product added to cart successfully");
	}
	
	
	
	// TC017 – Verify Go to Cart functionality
	@Test(priority = 17)
	public void verifyGoToCart() throws InterruptedException {
		 WebElement searchbox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
			searchbox.click();
			searchbox.sendKeys("shoes for women");
			searchbox.sendKeys(Keys.ENTER);
			Thread.sleep(3000);		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement product = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//span[.='Women Casual Sneakers Shoes CNV6053']")));
		    product.click();
		    Thread.sleep(3000);	
		    List<String> tabs = new ArrayList<>(driver.getWindowHandles());
		    driver.switchTo().window(tabs.get(tabs.size() - 1));
		    
	      Thread.sleep(3000);	
		WebElement addtoCart = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
	     addtoCart.click();
		
	WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(10));
    waits.until(ExpectedConditions.urlContains("cart"));
	Assert.assertTrue(driver.getCurrentUrl().contains("cart"), " Cart page not opened");
    System.out.println("Cart page opened successfully");
	}
	


	
	          
}