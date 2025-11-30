package DAY25;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathAxesDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		driver.manage().window().maximize();
		
		//self select the current node
		String text=driver.findElement(By.xpath("//a[.='Adani Green Energy']/self::a")).getText();
		System.out.println("Self:  "+text);  //Self:  Adani Green Energy
		
		//Parent - Select the parent of the currect node(always one)
	    text=driver.findElement(By.xpath("//a[.='Adani Green Energy']/parent::td")).getText();    //there is no text in parent class
		System.out.println("Parent:  "+text); 
		
		//Child - Select all the children of the current node(one or many)
	   List<WebElement> childs = driver.findElements(By.xpath("//a[.='Adani Green Energy']/ancestor::tr/child::td"));
	   System.out.println("No of child element: "+childs.size());   //6
	   
	   //Ancestor - Select all ancestor (parent,grandparent etc.)
	   text = driver.findElement(By.xpath("//a[.='Adani Green Energy']/ancestor::tr")).getText();
	   System.out.println("Ancestor :"+text);
	   
	   //Descendant - Select all descendant (children,grandchildren etc)of the current node
	   List<WebElement> descendant =  driver.findElements(By.xpath("//a[.='Adani Green Energy']/ancestor::tr/descendant::*"));
	   System.out.println("No of descendant nodes "+descendant.size());
	   
	   //Following - Select everything in the document after the closing tag of current role
	   List<WebElement> followingnodes=  driver.findElements(By.xpath("//a[.='Adani Green Energy']/ancestor::tr/following::tr"));
	   System.out.println("No of Following nodes "+followingnodes.size());
	   
	   
	}  
	}


