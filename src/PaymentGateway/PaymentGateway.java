package PaymentGateway;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PaymentGateway {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/payment-gateway/index.php");
		Thread.sleep(6000);
		Select dropdown = new Select(driver.findElement(By.name("quantity")));
		dropdown.selectByIndex(3);
		driver.findElement(By.xpath("//input[@value='Buy Now']")).click();
		
		driver.close();
		
	}

}