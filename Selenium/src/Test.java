import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {

	public static void main(String[] args) throws Exception {
		//1) Write a Selenium program to launch multiple browsers - Chrome , Edge, Firefox etc  
       WebDriver driver = new ChromeDriver();
       //WebDriver driver1 = new EdgeDriver();
       //WebDriver driver2 = new FirefoxDriver();
       
       //2)WAP to automate Facebook login page 
       /*
       driver.get("https://www.facebook.com/login.php/");
     WebElement username =  driver.findElement(By.xpath("//input[@autocomplete='username']"));
     username.sendKeys("bhartitiwari1706@gmail.com");
     WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
     password.sendKeys("bharti@1706");
     WebElement login = driver.findElement(By.xpath("//button[@name='login']"));
     login.click();
     */
       
       //3) WAP to automate Amazon login page 
       /*  
       driver.get("https://www.amazon.in/");
       WebElement hoverover = driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]"));
		Actions act = new Actions(driver);    //mouse action perform
		act.moveToElement(hoverover).perform();
		WebElement sigin =  driver.findElement(By.xpath("(//a[.='Sign in']/span)[1]"));
		sigin.click();
       WebElement email =  driver.findElement(By.xpath("//input[@name='email']"));
       email.sendKeys("luckydreams22@gmail.com");
       WebElement continuebutton =  driver.findElement(By.xpath("//input[@type='submit']"));
       continuebutton.click();
       WebElement password =  driver.findElement(By.xpath("//input[@name='password']"));
       email.sendKeys("luckyd22");
		WebElement siginn =  driver.findElement(By.xpath("//input[@id='signInSubmit']"));
		siginn.click();
		*/
       
       //4) WAP using locators linkText, PartialLinkText, TagName, ClassName
       
       
       //5) WAP to automate amazon application click on best seller using link text / partial link text
       /*driver.get("https://www.amazon.in/");
       WebElement continueshoppingbutton = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		continueshoppingbutton.click();
       try {
           // Click using full link text
           WebElement bestSellerLink = driver.findElement(By.linkText("Best Sellers"));
           bestSellerLink.click();
           System.out.println("Clicked on 'Best Sellers' using LINK_TEXT");
       } catch (Exception e) {
    	   WebElement bestSellerLink = driver.findElement(By.partialLinkText("Best"));
           bestSellerLink.click();
           System.out.println("Clicked on 'Best Sellers' using PARTIAL_LINK_TEXT");
       } driver.quit();     */
       
       
       
       //6) WAP to automate apollo pharmacy find doctor using  link text / partial link text 
      /* driver.get("https://www.apollopharmacy.in/");
       try {
           // Try using full link text
           WebElement findDoctorLink = driver.findElement(By.linkText("Find Doctor"));
           findDoctorLink.click();
           System.out.println("Clicked on 'Find Doctor' using LINK_TEXT");
       } catch (Exception e) {
           // If full link text fails, use partial link text
           WebElement findDoctorLink = driver.findElement(By.partialLinkText("Doctor"));
           findDoctorLink.click();
           System.out.println("Clicked on 'Find Doctor' using PARTIAL_LINK_TEXT");
           try { Thread.sleep(5000); } catch (InterruptedException f) { f.printStackTrace(); }}
           driver.quit();
           */
       
       
       //7) WAP to automate- First Name, last name, Email, Password, Present & Permanent Address and Pincode Fields In url : https://grotechminds.com/registration/                                                           WAP
       /*
       driver.get("https://grotechminds.com/registration/");
       driver.manage().window().maximize();
       WebElement firstName = driver.findElement(By.id("fname"));
       firstName.sendKeys("bharti");
       WebElement lastName = driver.findElement(By.id("lname"));
       lastName.sendKeys("tiwari");
       WebElement email = driver.findElement(By.id("email"));
       email.sendKeys("john.doe@example.com");
       WebElement password = driver.findElement(By.id("password"));
       password.sendKeys("SecurePass123");
       WebElement presentAddress = driver.findElement(By.id("Present-Address"));
       presentAddress.sendKeys("123, MG Road, Bangalore");
       WebElement permanentAddress = driver.findElement(By.id("Permanent-Address"));
       permanentAddress.sendKeys("456, Residency Road, Bangalore");
       WebElement pincode = driver.findElement(By.id("Pincode"));
       pincode.sendKeys("560001");

       System.out.println("Form fields filled successfully ✅");
       */
       
       
       //8)WAP to type Gold Price Today on Google search text field using Absolute X-path 'https://www.google.com'
       /*  
       driver.manage().window().maximize();
       driver.get("https://www.google.com/");
       WebElement searchbar = driver.findElement(By.xpath("//textarea[@title='Search']"));
       searchbar.sendKeys("Gold Price Today");
       searchbar.sendKeys(Keys.ENTER);
       System.out.println("Typed 'Gold Price Today' in Google search ✅");
       */
       
       //9)WAP to find out search text field on Amazon using Relative x-path 'https://www.amazon.in/' 
       /* 
       driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();     //to import the element CONTROL+SHIFT+O
		//WebElement continueshoppingbutton = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		//continueshoppingbutton.click();
		WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
		searchbar.sendKeys("Laptop");
		searchbar.sendKeys(Keys.ENTER);
		*/
       
       //WAP to login Amazon application using Relative X-path
       //10) WAP on search text field of Google application using Relative X-path 'https://www.google.com'  
       /*driver.manage().window().maximize();
       driver.get("https://www.google.com/");
       WebElement searchbar = driver.findElement(By.xpath("//textarea[@title='Search']"));
       searchbar.sendKeys("Gold Price Today");
       searchbar.sendKeys(Keys.ENTER);
       */
       
       //11) WAP tp print all links of the page  
      /* driver.get("https://www.amazon.com/");
       driver.manage().window().maximize();
       WebElement continueshoppingbutton = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		continueshoppingbutton.click();
       List<WebElement> links = driver.findElements(By.xpath("//a"));
       System.out.println("Total Links: " + links.size());
       for (WebElement link : links) {
           System.out.println("Text: " + link.getText() + " | URL: " + link.getAttribute("href"));
       }*/
       
       
       //12) WAP to check the elements are enabled, displayed and selected or not  
       /*
       driver.get("https://www.amazon.com/");
       driver.manage().window().maximize();
       WebElement continueshoppingbutton = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		continueshoppingbutton.click();
       WebElement searchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
       System.out.println("Search Box Displayed: " + searchBox.isDisplayed());
       System.out.println("Search Box Enabled: " + searchBox.isEnabled());
       */
       
       //13)WAP to handle iframe
       /*driver.get("https://netbanking.hdfcbank.com/netbanking/");
		WebElement frame = driver.findElement(By.xpath("//frame[@name='login_page']"));
		driver.switchTo().frame(frame);
		Thread.sleep(2000);
		WebElement usedid = driver.findElement(By.xpath("//input[@name='fldLoginUserId']"));
		usedid.sendKeys("bharti");
		*/
       
       
       //14) WAP to switch to another window
       driver.get("https://www.amazon.in");
		//WebElement continueshopping = driver.findElement(By.xpath("//button[.='Continue shopping']"));
		//continueshopping.click();
		WebElement searchbox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		searchbox.click();
		searchbox.sendKeys("shoes for women");
		searchbox.sendKeys(Keys.ENTER);

	Thread.sleep(4000);
	WebElement product = driver.findElement(By.xpath("//span[.='Women Casual Sneakers Shoes CNV6053']"));
	product.click();

     Set<String> handle = driver.getWindowHandles();
     Iterator<String> window =handle.iterator();
     String pwin = window.next();
     String cwin = window.next();
     driver.switchTo().window(cwin);
	WebElement addtoCart = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
	addtoCart.click();

	
	//WAP to take screenshot using Math.random(),object and Time   
	//WAP on handling Autosuggestions

	}

	}
