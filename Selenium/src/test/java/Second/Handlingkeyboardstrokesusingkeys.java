package Second;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


//key class---->static keys
//robot class--->Non static keys

public class Handlingkeyboardstrokesusingkeys {
public static void main(String[] args) throws Throwable {
	WebDriver driver=new ChromeDriver();
	//driver.get("https://www.saucedemo.com/v1");
	//driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	//driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
	//driver.get("https://www.makemytrip.com");
	//driver.get("https://www.flipkart.com");
	driver.get("https://www.facebook.com");
	//driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
	//driver.get("https://www.kayak.com");
	driver.manage().window().maximize();
	
	//normal method
//	driver.findElement(By.name("user-name")).sendKeys("standard_user");
//	driver.findElement(By.id("password")).sendKeys("secret_sauce");
//	driver.findElement(By.className("btn_action")).click();
	
	//for enter key
	//case1:(By using a variable)
//	driver.findElement(By.name("user-name")).sendKeys("standard_user");
//	WebElement password = driver.findElement(By.id("password"));
//	password.sendKeys("secret_sauce");
//	password.sendKeys(Keys.ENTER);
	
	//case2:(without using the variable in a single line)
//	driver.findElement(By.name("user-name")).sendKeys("standard_user");
//	driver.findElement(By.id("password")).sendKeys("secret_sauce",Keys.ENTER);
	
	//for tab and enter
	//driver.findElement(By.name("user-name")).sendKeys("standard_user",Keys.TAB,"secret_sauce",Keys.ENTER);
	
//	WebElement username = driver.findElement(By.name("user-name"));
//	username.sendKeys("standard_user",Keys.TAB,"secret_sauce",Keys.ENTER);
//	
//	WebElement username = driver.findElement(By.name("user-name"));
//	username.sendKeys("standard_user",Keys.CONTROL+"a");
//	username.sendKeys(Keys.CONTROL+"c");
//	username.sendKeys(Keys.TAB,Keys.CONTROL+"v");
	
//	driver.findElement(By.name("user-name")).sendKeys("standard_user");
//	Robot robo = new Robot();
//	robo.keyPress(KeyEvent.VK_CONTROL);
//	robo.keyPress(KeyEvent.VK_A);
//	robo.keyRelease(KeyEvent.VK_CONTROL);
//	robo.keyRelease(KeyEvent.VK_A);
//	
//	robo.keyPress(KeyEvent.VK_CONTROL);
//	robo.keyPress(KeyEvent.VK_C);
//	robo.keyRelease(KeyEvent.VK_CONTROL);
//	robo.keyRelease(KeyEvent.VK_C);
//	
	
	//passing credentials by using action class.There are more lines of code just to login into an application 
	//Actions act = new Actions(driver);
	//1.send key
//	WebElement username = driver.findElement(By.name("user-name"));
//	WebElement password = driver.findElement(By.id("password"));
//	WebElement login = driver.findElement(By.cssSelector("[type='submit']"));
//	act.sendKeys(username,"standard_user" ).perform();
//	act.sendKeys(password,"secret_sauce" ).perform();
//	act.click(login).perform();
	
	//or
	
	//optimizing the code
	//act.sendKeys(username,"standard_user" ).sendKeys(password,"secret_sauce" ).click(login).build().perform();
	
	
	//2.for rightclicking action
//	WebElement ele = driver.findElement(By.xpath("//span[text()='Fashion']"));
//	act.moveToElement(ele).perform();
//	WebElement elem = driver.findElement(By.xpath("//span[text()='Minutes']"));
//	act.contextClick(elem).perform();
	
	
	//drag and drop
//	WebElement src = driver.findElement(By.id("draggable"));
//	WebElement des = driver.findElement(By.id("droppable"));
//	act.clickAndHold(src).perform();
//	act.release(des).perform();
//	 or
//	act.clickAndHold(src).release(des).build().perform();
//	 
//	 or
//	act.dragAndDrop(src, des).perform();
	
	
	//for double clicking
//	WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
//	act.doubleClick(doubleclick).perform();
	
	//randomly clicking the action
	//act.moveByOffset(20,30 ).click().perform();
	
	
	//hangling svg(scalable vector graph) tag
	
	
	//handling sugession list
//	driver.findElement(By.cssSelector("[name='q']")).sendKeys("nike");
//	Thread.sleep(2000);
//	List<WebElement> sug = driver.findElements(By.cssSelector("[class='_3D0G9a']"));
//	for (WebElement sugg : sug) {
//		System.out.println(sugg.getText());
//		if(sugg.getText().contains("nike backpack")) {
//			sugg.click();
//		}
//	}
	
	
	//23-08-2025
	
	//handling the drop down
	//1.using keyboard strokes
	//2.using select class
		//1.select by index-----index starts from 0
		//2.select by value
		//3.select by visible text
	//3.using webelements
	
	
	//handling dropdown using keyboard(using keys class)
//	driver.findElement(By.xpath("//a[text()='Create new account']")).click();
//	WebElement day = driver.findElement(By.xpath("//select[@id='day']"));
//	day.click();
//	day.sendKeys(Keys.ARROW_UP);
//	day.sendKeys(Keys.ARROW_UP);
//	day.sendKeys(Keys.ARROW_UP);
//	
//	WebElement mon = driver.findElement(By.xpath("//select[@id='month']"));
//	mon.click();
//	mon.sendKeys(Keys.ARROW_DOWN);
//	mon.sendKeys(Keys.ARROW_DOWN);
//	
//	WebElement yr = driver.findElement(By.xpath("//select[@id='year']"));
//	yr.click();
//	yr.sendKeys(Keys.ARROW_DOWN);
//	yr.sendKeys(Keys.ARROW_DOWN);

	//handling dropdown using keyboard(using robot class)
//	Robot robot = new Robot();
//	robot.keyPress(KeyEvent.VK_DOWN);
//	robot.keyRelease(KeyEvent.VK_DOWN);
//	
//	robot.keyPress(KeyEvent.VK_DOWN);
//	robot.keyRelease(KeyEvent.VK_DOWN);
	
	
//	//using select class(if the html tag starts with select use this)
//	driver.findElement(By.xpath("//a[text()='Create new account']")).click();
//	WebElement day = driver.findElement(By.xpath("//select[@id='day']"));
//	Select select = new Select(day);
//	//select.selectByIndex(24);
//	select.selectByValue("30");
//	List<WebElement> allelements = select.getOptions();   //for printing all the options in the console
//	for (WebElement days : allelements) {
//		System.out.println(days.getText());
//	}
//	
//	WebElement mon = driver.findElement(By.xpath("//select[@id='month']"));
//	Select select1 = new Select(mon);
//	//select1.selectByIndex(1);
//	//select1.selectByValue("9");
//	select1.selectByVisibleText("Sep");
//	List<WebElement> allelement = select1.getOptions();
//	for (WebElement mons : allelement) {
//		System.out.println(mons.getText());
//	}
//	
//	WebElement yr = driver.findElement(By.xpath("//select[@id='year']"));
//	Select select2 = new Select(yr);
//	//select2.selectByIndex(21);
//	select2.selectByValue("1989");
//	List<WebElement> allelementss = select2.getOptions();
//	for (WebElement yrs : allelementss) {
//		System.out.println(yrs.getText());
//	}
	
	//selecting and deselecting multiple values
//	WebElement sel = driver.findElement(By.name("Month"));
//	Select select = new Select(sel);
//	
//	select.selectByIndex(4);//we can also use select by value,or visibletext
//	Thread.sleep(1000);
//	
//	select.selectByIndex(9);
//	Thread.sleep(1000);
//	
//	//select.deselectByIndex(4);//deselect by value/visible text
//	//select.deselectAll();
//	System.out.println(select.isMultiple());
//	
////	List<WebElement> all = select.getAllSelectedOptions();
////	for (WebElement alll : all) {
////		System.out.println(alll.getText());
////	}
//	
//	WebElement one = select.getFirstSelectedOption();
//	
//		System.out.println(one.getText());
	
	
	//by using web elements(by sing location)
	driver.findElement(By.xpath("//a[text()='Create new account']")).click();
	driver.findElement(By.xpath("//option[text()='10']")).click();
	
}
}
