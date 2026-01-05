package Facebook;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		Select dropdown = new Select(driver.findElement(By.name("country")));
		//dropdown.selectByVisibleText("INDIA");
		dropdown.selectByIndex(5);
	}

}
