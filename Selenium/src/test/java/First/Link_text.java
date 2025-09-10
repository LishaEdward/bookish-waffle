package First;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link_text {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		//driver.get("https://www.flipkart.com");
		//driver.get("https://www.saucedemo.com/v1");
		driver.manage().window().maximize();
		
		
		//Linktext
		//driver.findElement(By.linkText("MX Player")).click();
		//driver.findElement(By.linkText("Electronics")).click();
		
		//PartialLinktext
		//driver.findElement(By.partialLinkText("Today's Deals")).click();
		
		//cssSelctor
		//syntax 1:-[Attribute Name='Attribute Value']
//		driver.findElement(By.cssSelector("[data-test='username']")).sendKeys("standard_user");
//		driver.findElement(By.cssSelector("[placeholder='Password']")).sendKeys("secret_sauce");
////		driver.findElement(By.cssSelector("[type='submit']")).click();
//		
		//syntax 2:-htmltag[Attribute Name='Attribute Value']
		//driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		//syntax 3:-id attribute: #Attributevalue
		//driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		
		//syntax 4:-id attribute:htmltag#Attributevalue
		//driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		
		//syntax 5:-classname() : .attribute value
		//driver.findElement(By.cssSelector(".btn_action")).click();
		
		//syntax 6:-classname():  htmltag.attrinute value
		//driver.findElement(By.cssSelector("input.btn_action")).click();
		
		
		//this is the actual path but by using contains we can optimize the length of the path:::input[contains(@placeholder,'Search Amazon.in')]
		//driver.findElement(By.xpath("//input[contains(@placeholder,'S')]")).sendKeys("puma");
		
		//a[contains(text(),'MX Player')]
		//driver.findElement(By.xpath("//a[contains(text(),'yer')]")).click();
		
		//by using and
		//driver.findElement(By.xpath("//input[@type='text' and @placeholder='Search Amazon.in']")).sendKeys("nike");
		//by using or
		//driver.findElement(By.xpath("//input[@id='nav-search-submit-button' or @type='submit']")).sendKeys("puma");
		
		
		driver.findElement(By.cssSelector("[type='text']")).sendKeys("iphone");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		//driver.findElement(By.xpath("//button[@id='a-autoid-1-announce']")).click();
		//driver.findElement(By.xpath("(//button[@type='button'])[1]")).click();
		
	}

}
