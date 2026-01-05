package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.navigate().to("https://demo.guru99.com/test/newtours/login.php");
		driver.findElement(By.name("userName")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("password")).sendKeys("aabc1234");
		driver.findElement(By.name("submit")).click();
		System.out.println("Login Sucessfully");
		
	}

}
