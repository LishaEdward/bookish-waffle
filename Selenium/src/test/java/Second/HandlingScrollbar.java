//package Second;
//
//import java.awt.AWTException;
//import java.awt.Robot;
//import java.awt.event.KeyEvent;
//import java.util.Iterator;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.devtools.idealized.Javascript;
//
//public class HandlingScrollbar {
//	public static void main(String[] args) throws Throwable {
//		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.amazon.com");
//		driver.manage().window().maximize();
//		
//		//by using robo class 
////		Robot robo = new Robot();
////		robo.keyPress(KeyEvent.VK_PAGE_DOWN);
////		robo.keyRelease(KeyEvent.VK_PAGE_DOWN);
////		Thread.sleep(1000);
////		robo.keyPress(KeyEvent.VK_PAGE_DOWN);
////		robo.keyRelease(KeyEvent.VK_PAGE_DOWN);
////		Thread.sleep(1000);
////		robo.keyPress(KeyEvent.VK_PAGE_DOWN);
////		robo.keyRelease(KeyEvent.VK_PAGE_DOWN);
////		Thread.sleep(1000);
////		robo.keyPress(KeyEvent.VK_PAGE_DOWN);
////		robo.keyRelease(KeyEvent.VK_PAGE_DOWN);
////		Thread.sleep(1000);
////		
////		robo.keyPress(KeyEvent.VK_PAGE_UP);
////		robo.keyRelease(KeyEvent.VK_PAGE_UP);
////		Thread.sleep(1000);
//		
//		//by using javascript executer
////		JavascriptExecutor js=(JavascriptExecutor)driver;
////    for(int i=0;i<=5;i++) {
////			js.executeScript("window.scrollBy(0,500)");
////		Thread.sleep(1000);
////	}
////		
////		
////		for (int i = 5; i >1; i--) {
////		js.executeScript("window.scrollBy(0,-500)");
////			Thread.sleep(1000);
//		
//		WebElement ele=driver.findElement(By.linkText("Instagram"));
//		System.out.println(ele.getLocation().getX());
//		System.out.println(ele.getLocation().getY());
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("window.scrollBy(1049,787)");
//		ele.click();
//
//		
//		
//			
//		}
//		
//	}
//
//}
