package Insurance;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class InsuranceLogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demo.guru99.com/insurance/v1/index.php");
		driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("password")).sendKeys("1234@2131");
		driver.findElement(By.name("submit")).click();
		System.out.println("Login done");
	}

}
