package DAY24;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDynamicAttributes {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		//Handling Dynamic Attributes like start and stop with id
		//tagname[@id='start' or @id='stop']
		//tagname[contains(@id,'st')]      //common value
		//tagname[starts-with(@id,'st')]

       //ex.1 - name=xyz001   --change to xyz002 ---xyz003---xyz004
		//tagname[contains(@name,'xyz')]
		//tagname[contains(@name,'00')]
		//tagname[starts-with(@name,'xyz')]
		
		//ex.2 - name- 001xyz--change to 002xyz---003xyz---004xyz
		//tagname[contains(@name,'xyz')]
		//tagname[contains(@name,'00')]
	   
		//ex.3 - name-101xyz--->201xyz---->301xyz--->401xyz
		//tagname[contains(@name,'xyz')]
		
		
		
		//very important
		//chained xpath(when u dont have any attriute and even dont have any text() value
		//we have to go to the parent element jbtk element na mile
		//div[@id='logo']/a/img     -  parent the  child
		
		
		
	}

}
