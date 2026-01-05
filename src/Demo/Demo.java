package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.findElement(By.name("firstName")).sendKeys("Sahil");
		driver.findElement(By.name("lastName")).sendKeys("Mor");
		driver.findElement(By.name("phone")).sendKeys("9671957018");
		driver.findElement(By.name("userName")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("address1")).sendKeys("Gohana");
		driver.findElement(By.name("city")).sendKeys("Sonipat");
		driver.findElement(By.name("state")).sendKeys("Haryana");
		driver.findElement(By.name("postalCode")).sendKeys("131301");
		driver.findElement(By.name("country")).sendKeys("ALBANIA");
		driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("password")).sendKeys("aabc1234");
		driver.findElement(By.name("confirmPassword")).sendKeys("aabc1234");
		driver.findElement(By.name("submit")).click();
		
		
	}

}
