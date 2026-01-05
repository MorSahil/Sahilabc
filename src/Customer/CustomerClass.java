package Customer;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomerClass {

	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/telecom/index.html");
		driver.findElement(By.cssSelector("#one > div > div.flex-item.left > div:nth-child(1) > h3 > a")).click();
		
		driver.get("https://demo.guru99.com/telecom/addcustomer.php");
		Thread.sleep(9000);
		driver.findElement(By.xpath("//label[@for='done']")).click();
		driver.findElement(By.name("fname")).sendKeys("Sahil");
		driver.findElement(By.name("lname")).sendKeys("Mor");
		driver.findElement(By.name("emailid")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("addr")).sendKeys("Gohana, Haryana");
		driver.findElement(By.name("telephoneno")).sendKeys("1234567890");
		driver.findElement(By.name("submit")).click();
		
		
		
		
	}

}
