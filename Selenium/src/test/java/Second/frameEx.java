package Second;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class frameEx {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//driver.get("https://demo.automationtesting.in/Frames.html");
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		
		//handling iframes
		//case1://by using index
//	driver.switchTo().frame(0);
//		driver.findElement(By.cssSelector("[type='text']")).sendKeys("ghg");
		
		
//		//case2://by using id attribute
//		driver.switchTo().frame("singleframe");
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("hello");
		
		
		
		//case3: by using name attribute
//		driver.switchTo().frame("singleframe");
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("hello");
		
		
		
		//case4:by using web elements
//		WebElement webel = driver.findElement(By.xpath("//iframe[@id='singleframe']"));
//		driver.switchTo().frame(webel);
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("hello");
		
		
		
		//handling nested frames
//		driver.switchTo().frame("frame-top");
//		driver.switchTo().frame("frame-left");
//		String ele = driver.findElement(By.xpath("//body[contains(text(),'LEFT')]")).getText();
//		System.out.println(ele);
		
//		driver.switchTo().frame("frame-top");
//		driver.switchTo().frame("frame-left");
//		String leftframe=driver.findElement(By.xpath("//body[contains(text(),'LEFT')]")).getText();
//		System.out.println(leftframe);
		
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-left");
		String leftframe=driver.findElement(By.xpath("//body[contains(text(),'LEFT')]")).getText();
		System.out.println(leftframe);
		driver.switchTo().parentFrame();
		driver.switchTo().frame("frame-middle");
		String middle = driver.findElement(By.xpath("//div[text()='MIDDLE']")).getText();
		System.out.println(middle);
//		driver.switchTo().parentFrame();
//		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frame-bottom");
		String bottom = driver.findElement(By.xpath("//body[contains(text(),'BOTTOM')]")).getText();
		System.out.println(bottom);
		
	}

}
