package Facebook;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drop {
	
	public static void main (String[]args) {
	
	ChromeDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://practice.expandtesting.com/dropdown#google_vignette");
	Select dropdown = new Select(driver.findElement(By.id("dropdown")));
	dropdown.selectByIndex(1);
	
	
		
	}

}
