package Second;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//for using multiple elements
public class one {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.makemytrip.com");
		//driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();

		List<WebElement> alllinks = driver.findElements(By.xpath("//a"));
		for (WebElement links : alllinks) {
		//System.out.println(links.getText());  //only for printing visible text
		System.out.println(links.getAttribute("href"));//for geting all the links
		
		
		
		
			
		}
	}

}
