package Customer;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TariffPlanToCustomer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/telecom/index.html");
		driver.findElement(By.cssSelector("#one > div > div.flex-item.left > div:nth-child(2) > h3 > a")).click();
		
		driver.get("https://demo.guru99.com/telecom/assigntariffplantocustomer.php");
		driver.findElement(By.name("customer_id")).sendKeys("1234");
		driver.findElement(By.name("submit")).click();

	}

}
