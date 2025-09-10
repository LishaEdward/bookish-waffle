package Second;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazonassesment {
	public static void main(String[] args) {
		
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in");
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("nike");
	List<WebElement> sug = driver.findElements(By.xpath("//div[@class='s-suggestion s-suggestion-ellipsis-direction']"));
	for (WebElement sugg : sug) {
		System.out.println(sugg.getText());
		
	}

}
}
