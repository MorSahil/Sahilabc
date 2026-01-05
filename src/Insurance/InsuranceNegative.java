package Insurance;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class InsuranceNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demo.guru99.com/insurance/v1/register.php");
		driver.findElement(By.name("title")).sendKeys("Tiger");
		driver.findElement(By.name("firstname")).sendKeys("@@121");
		driver.findElement(By.name("lastname")).sendKeys("121@@");
		driver.findElement(By.name("phone")).sendKeys("sahilmor");
		driver.findElement(By.name("year")).sendKeys("2000");
		driver.findElement(By.name("month")).sendKeys("Jan");
		driver.findElement(By.name("email")).sendKeys("abc@gmail@com");
		driver.findElement(By.name("password")).sendKeys("12");
		driver.findElement(By.name("c_password")).sendKeys("31");
		driver.findElement(By.name("submit")).click();
		
		System.out.println("Login Sucess");
	}

}
