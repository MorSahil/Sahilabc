package Customer;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MultipleClass {

	public ChromeDriver driver;
	
	String url = "https://demoqa.com/automation-practice-form";
	
	@BeforeMethod
	public void open() {
	
		 driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
	}
	
	@Test
	public void start() {
	
	driver.findElement(By.id("firstName")).sendKeys("Sahil");
		
	}
	@AfterMethod
	
	public void close() {
	
	driver.close();
	}
		
	
	
}
