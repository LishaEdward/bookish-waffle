package First;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v136.systeminfo.SystemInfo;

public class webElementsEx {
	public static void main(String[] args) throws Throwable  {
		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.saucedemo.com/v1");
		driver.get("https://www.flipkart.com");
		//driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
		
//		WebElement loc = driver.findElement(By.xpath("//a[text()='മലയാളം']"));
//		System.out.println(loc.getLocation().getX());
//		System.out.println(loc.getLocation().getY());
//		
//		System.out.println(loc.getSize().getHeight());
//		System.out.println(loc.getSize().getWidth());
//		
//		System.out.println(loc.getRect().getX());
//		System.out.println(loc.getRect().getY());
//		System.out.println(loc.getRect().getHeight());
//		System.out.println(loc.getRect().getWidth());
		
//		 String name = driver.findElement(By.cssSelector("[id='email']")).getTagName();
//		System.out.println(name);
//		
//		WebElement ty = driver.findElement(By.cssSelector("[type='text']"));
//		System.out.println(ty.getAttribute("type"));
//		System.out.println(ty.getDomAttribute("type"));
//		
//		System.out.println(ty.getDomProperty("childElementCount"));
//		
//		to get the style of an element
//		WebElement size = driver.findElement(By.xpath("//span[text()='TVs & Appliances']"));
//		System.out.println(size.getCssValue("font-family"));
//		
//		WebElement font = driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
//		System.out.println(font.getCssValue("font-size"));
//		System.out.println(font.getCssValue("color"));
//		
//		System.out.println(font.getAriaRole());
		
		//what is present in the application print it like that
		WebElement im = driver.findElement(By.xpath("//img[@title='Flipkart']"));
		System.out.println(im.getAccessibleName());
		
		//gettext()
		
//		WebElement image = driver.findElement(By.cssSelector("[alt='Facebook']"));
//		if(image.isDisplayed()) {
//			System.out.println("Image is present");
//		}
//		else {
//			System.out.println("Image is not present");
//		}
		
//		WebElement ene = driver.findElement(By.xpath("//a[text()='Create new account']"));
//		if(ene.isEnabled()) {
//			ene.click();
//		}
//		else {
//			System.out.println("not enabled");
//		}
//		
//		
//		WebElement sele = driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
//		sele.click();
//		if(sele.isSelected()) {
//			System.out.println("selected");
//		}
//		else
//		{
//			System.out.println("not selected");
//		}
////		WebElement search = driver.findElement(By.cssSelector("[name='q']"));
////		search.sendKeys("fossil");
////		search.submit();
	
		
//		WebElement username = driver.findElement(By.name("user-name"));
//		username.sendKeys("lisha");
//		Thread.sleep(2000);
//		username.clear();
//		Thread.sleep(2000);
//		username.sendKeys("standard_user");
//		
//		WebElement password = driver.findElement(By.cssSelector("[type='password']"));
//		password.sendKeys("secret_sauce");
//		password.submit();
//		WebElement login = driver.findElement(By.cssSelector("[type='submit']"));
//		login.click();
		

	}
}
