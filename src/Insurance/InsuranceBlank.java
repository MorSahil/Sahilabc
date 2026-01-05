package Insurance;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class InsuranceBlank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demo.guru99.com/insurance/v1/register.php");
		driver.findElement(By.name("submit")).click();
	}

}
