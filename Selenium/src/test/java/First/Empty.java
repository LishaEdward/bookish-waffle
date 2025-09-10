package First;

import java.awt.Dimension;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.chrome.ChromeDriver;

public class Empty {
	public static void main(String [] args) {
	
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		Dimension dim = new Dimension(500,600);
	//	driver.manage().window().setSize(dim);
	//	Options position=driver.manage();
		
				
	}
}
	


