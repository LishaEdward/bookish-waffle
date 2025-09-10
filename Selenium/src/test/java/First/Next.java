package First;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Next {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/edwar/Downloads/sample1.html");
		
		//driver.findElement(By.cssSelector("[placeholder='username']")).sendKeys("Qspiders");
		driver.manage().window().maximize();
		//driver.findElement(By.cssSelector("[href='https://www.amazon.in/']")).click();	
		
		
		//for visible text
		driver.findElement(By.xpath("//option[text()='India']")).click();
		
		
		
	}


}
