package Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class PriorityClass {
	
	
		@Test(priority = 0)
			public void openyoutube(){
				// TODO Auto-generated method stub
				ChromeDriver driver = new ChromeDriver ();
				driver.manage().window().maximize();
				driver.get("https://www.youtube.com");
			}

		@Test(priority = 1)
			public void openfacebook() {
			
			FirefoxDriver driver = new FirefoxDriver();
			driver.manage().window().maximize();
			driver.get("https://www.facebook.com");
		}

		@Test(priority = 2)
			public void opengoogle() {
			EdgeDriver driver = new EdgeDriver();
			driver.get("https://www.google.com");
			
		}
		

}



