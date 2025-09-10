//8 locators
//id()					:attribute name="attribute value"
//name()				:attribute name="attribute value"
//className()			:attribute name="attribute value"
//linktext()			:>Vissible text<
//partialLinktext()		:>Vissible text<
//cssSelector()
//syntax 1:-[Attribute Name='Attribute Value']
//syntax 2:-htmltag[Attribute Name='Attribute Value']
//syntax 3:-id attribute	: #Attributevalue
//syntax 4:-id attribute	:htmltag#Attributevalue
//syntax 5:-classname() 	: .attribute value
//syntax 6:-classname()		:  htmltag.attribute value

//xpath()
//1.absolute xpath(by /[not always used)
//2.relative xpath
//xpath by single attribute
	//1.xpath by attribute
		//syntax://htmltag[@attribute name='Attribute value']
	//2.xpath by visibletext
		//syntax://htmltag[text()='attribute value']
	//3.xpath by contains attribute(for optimizing we use this)
		//syntax://htmltag[contains(@attribute name,'attribute value')]
	//4.xpath by contains visible text(for optimizing we use this)
		//syntax://htmltag[contains(text(),'attribute value')]
//xpath by multiple attributes(by and,or operators)
	//1.//htmltag[@attribute name='attribute value' and @attribute name='attribute value']
	//2.//htmltag[text()='attribute value' and @attribute name='attribute value']
	//3.//htmltag[contains(@attribute name,'attribute value' and text()='attribute value']
	//4.//htmltag[contains(text(),'attribute value' and  @attribute name='attribute value']




//tagname()

package First;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Locators {
	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://www.saucedemo.com/v1");
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		
		//id
//		driver.findElement(By.id("user-name")).sendKeys("standard_user");
//		Thread.sleep(3000);
//		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		Thread.sleep(3000);
//		driver.findElement(By.id("login-button")).click();
		
		
		//name ,id and classname
//		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		driver.findElement(By.className("btn_action")).click();
//		
		
		List<WebElement> alllinks = driver.findElements(By.tagName("a"));
		System.out.println(alllinks.size());
		List<WebElement> allimg = driver.findElements(By.tagName("img"));
		System.out.println(allimg.size());
		
		
	}

}
