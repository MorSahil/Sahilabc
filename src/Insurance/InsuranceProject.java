package Insurance;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class InsuranceProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to("https://demo.guru99.com/insurance/v1/index.php");
			driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
			driver.findElement(By.name("password")).sendKeys("1234@2131");
			driver.findElement(By.name("submit")).click();
			
			driver.get("https://demo.guru99.com/insurance/v1/header.php");
			driver.findElement(By.id("ui-id-2")).click();
			driver.findElement(By.id("ui-id-3")).click();
			driver.findElement(By.id("ui-id-4")).click();
			driver.findElement(By.id("ui-id-5")).click();
			//driver.findElement(By.name("0")).sendKeys("At home");
			//driver.findElement(By.name("windscreenrepair")).sendKeys("No");
		//driver.findElement(By.name("incidents")).sendKeys("1234");
			//driver.findElement(By.name("registration")).sendKeys("1234");
			//driver.findElement(By.name("mileage")).sendKeys("1234");
			//driver.findElement(By.name("value")).sendKeys("1234");
			//driver.findElement(By.name("parkinglocation")).sendKeys("Public Place");
			//driver.findElement(By.name("year")).sendKeys("2018");
			//driver.findElement(By.name("month")).sendKeys("April");
			//driver.findElement(By.name("date")).sendKeys("4");
			//driver.findElement(By.cssSelector("#new_quotation > div.actions > input.btn.btn-default")).click();
			//driver.findElement(By.id("resetquote")).click();
			//driver.findElement(By.name("submit")).click();
			
			
		

	}

}
