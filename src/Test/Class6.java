package Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Class6 {
	
	@Test
	public void open5() {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.yahoo.com");
		
		
	}

}
