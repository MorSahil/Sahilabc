package Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NewClass {
	@Test
public void openyoutube() {
	FirefoxDriver driver = new FirefoxDriver();
	driver.get("https://www.youtube.com");
	
	
}
	@Test (dependsOnMethods = "openyoutube")
	public void openfacebook() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.youtube.com");
	}
	
}
