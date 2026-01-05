package Customer;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomerNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/telecom/index.html");
		driver.findElement(By.cssSelector("#one > div > div.flex-item.left > div:nth-child(1) > h3 > a")).click();
		
		driver.get("https://demo.guru99.com/telecom/addcustomer.php");
		driver.findElement(By.xpath("//label[@for='done']")).click();
		driver.findElement(By.name("fname")).sendKeys("@@#123");
		driver.findElement(By.name("lname")).sendKeys("@@#$1122");
		driver.findElement(By.name("emailid")).sendKeys("abc.com");
		driver.findElement(By.name("addr")).sendKeys("G@#!@!RT");
		driver.findElement(By.name("telephoneno")).sendKeys("sahilmo");
		driver.findElement(By.name("submit")).click();
		
	}

}
