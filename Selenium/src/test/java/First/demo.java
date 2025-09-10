package First;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		//difference between find element and find elements
		driver.findElement(By.cssSelector("[type='text']")).sendKeys("iphone");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		List<WebElement> alltext = driver.findElements(By.cssSelector("[class='KzDlHZ']"));
		List<WebElement> allprice = driver.findElements(By.cssSelector("[class='Nx9bqj _4b5DiR']"));
		//in list - the order of the elements will be preserved
		//in set  - the order of the elements will not be preserved.they will be in shuffled order.
		for(int i=0;i<alltext.size();i++) {
		//for (WebElement all:alltext) {
			//System.out.println(all.getText());

			System.out.println("name="+alltext.get(i).getText()+", price ="+allprice.get(i).getText());
		}	
		}
	}


