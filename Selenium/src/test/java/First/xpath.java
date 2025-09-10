package First;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		//driver.get("https://www.saucedemo.com/v1");
		driver.manage().window().maximize();
		
		
//		//xpath-navigate through immediate child by using a forward /
//		driver.findElement(By.xpath("html/body/div[2]/div[1]/div[1]/div[1]/form/input[1]")).sendKeys("standard_user");
//		driver.findElement(By.xpath("html/body/div[2]/div[1]/div[1]/div[1]/form/input[2]")).sendKeys("secret_sauce");
//		driver.findElement(By.xpath("html/body/div[2]/div[1]/div[1]/div[1]/form/input[3]")).click();
		
		
		//relative xpath
		//xpath by attribute  syntax: //htmltag[@attributename='attribute value']
//		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");
//		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("secret_sauce");
//		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		driver.findElement(By.xpath("//a[@data-csa-c-content-id='nav_cs_fashion']")).click();
	}

}
