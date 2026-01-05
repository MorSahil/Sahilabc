package Insurance;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class InsuranceReset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demo.guru99.com/insurance/v1/register.php");
		driver.findElement(By.name("title")).sendKeys("Doctor");
		driver.findElement(By.name("firstname")).sendKeys("Sahil");
		driver.findElement(By.name("lastname")).sendKeys("Mor");
		driver.findElement(By.name("phone")).sendKeys("9671957018");
		driver.findElement(By.id("resetform")).click();
		
		System.out.println("Reset done");
	}

}
