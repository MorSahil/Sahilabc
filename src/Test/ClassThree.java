package Test;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class ClassThree {
	@Test(priority = 1)
	public void opengoogle() {
		// TODO Auto-generated method stub

	EdgeDriver driver = new EdgeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://www.google.com");
	
	}
}
	
