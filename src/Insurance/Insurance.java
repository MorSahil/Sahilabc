package Insurance;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Insurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demo.guru99.com/insurance/v1/register.php");
		driver.findElement(By.name("title")).sendKeys("Doctor");
		driver.findElement(By.name("firstname")).sendKeys("Sahil");
		driver.findElement(By.name("lastname")).sendKeys("Mor");
		driver.findElement(By.name("phone")).sendKeys("9671957018");
		driver.findElement(By.name("year")).sendKeys("1995");
		driver.findElement(By.name("month")).sendKeys("January");
		driver.findElement(By.name("date")).sendKeys("2");
		driver.findElement(By.name("licencetype")).sendKeys("Provisional");
		driver.findElement(By.name("licenceperiod")).sendKeys("2");
		driver.findElement(By.name("occupation")).sendKeys("Doctor");
		driver.findElement(By.name("street")).sendKeys("Baroda mor");
		driver.findElement(By.name("city")).sendKeys("sonipat");
		driver.findElement(By.name("county")).sendKeys("India");
		driver.findElement(By.name("post_code")).sendKeys("1313014");
		driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("password")).sendKeys("1234@2131");
		driver.findElement(By.name("c_password")).sendKeys("1234@2131");
		driver.findElement(By.name("submit")).click();
		
		System.out.println("Login Sucess");
		
		
		
		
		
	}

}
