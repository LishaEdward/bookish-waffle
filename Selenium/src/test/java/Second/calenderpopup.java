package Second;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class calenderpopup {


		public static void main(String[] args) throws Throwable {
			
			
			
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.makemytrip.com");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			Actions act = new Actions(driver);
			act.moveByOffset(10, 20).click().perform();
			driver.findElement(By.xpath("//span[text()='Departure']")).click();
			
//			Robot robo = new Robot();
//			robo.keyPress(KeyEvent.VK_PAGE_DOWN);
//			robo.keyPress(KeyEvent.VK_PAGE_DOWN);
			
			
			
			//dynamic xpath
			String monthname = "September 2025";
			String day = "25";
			driver.findElement(By.xpath("//div[text()='"+monthname+"']/ancestor::div[@class='DayPicker-Month']//p[text()='"+day+"']")).click();
			
		}

	}


