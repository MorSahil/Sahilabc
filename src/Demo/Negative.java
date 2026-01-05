package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Negative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.findElement(By.name("firstName")).sendKeys("mor12");
		driver.findElement(By.name("lastName")).sendKeys("sahil46");
		driver.findElement(By.name("phone")).sendKeys("morsahil");
		driver.findElement(By.name("userName")).sendKeys("abcgmailcom");
		driver.findElement(By.name("address1")).sendKeys("982171");
		driver.findElement(By.name("city")).sendKeys("@!121");
		driver.findElement(By.name("state")).sendKeys("98277@!");
		driver.findElement(By.name("postalCode")).sendKeys("haryana");
		//driver.findElement(By.name("country")).sendKeys("ALBANIA");
		driver.findElement(By.name("email")).sendKeys("White90@12");
		driver.findElement(By.name("password")).sendKeys("#@test@1");
		driver.findElement(By.name("confirmPassword")).sendKeys("teywhst");
		driver.findElement(By.name("submit")).click();
		
	}

}
