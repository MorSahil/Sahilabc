package Customer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNG {
	public WebDriver driver;
	String url =  "https://www.facebook.com";
	
	@BeforeMethod
    public void setUp() {
        // This runs BEFORE each @Test
       driver = new ChromeDriver();
       driver.get(url);
	}
	@Test
	public void OpenBrowser() {
		
		 driver.get(url);
		
		driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("abc1234");
	//	driver.findElement(By.id("u_0_5_wc")).click();
	}
	@AfterMethod
	public void java() {
		
		driver.close();
		
	}
	
	
}
