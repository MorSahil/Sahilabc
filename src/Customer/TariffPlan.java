package Customer;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class TariffPlan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/telecom/index.html");
		driver.findElement(By.cssSelector("#one > div > div.flex-item.right > div:nth-child(1) > h3 > a")).click();
		
		driver.get("https://demo.guru99.com/telecom/addtariffplans.php");
		driver.findElement(By.name("rental")).sendKeys("1200");
		driver.findElement(By.name("local_minutes")).sendKeys("1400");
		driver.findElement(By.name("inter_minutes")).sendKeys("1500");
		driver.findElement(By.name("sms_pack")).sendKeys("1600");
		driver.findElement(By.name("minutes_charges")).sendKeys("1700");
		driver.findElement(By.name("inter_charges")).sendKeys("1800");
		driver.findElement(By.name("sms_charges")).sendKeys("1900");
		driver.findElement(By.name("submit")).click();
		//driver.findElement(By.cssSelector("#main > div > form > div > div.\\36 u\\$ > ul > li:nth-child(2) > input")).click();
		
	}

}
