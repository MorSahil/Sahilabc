package Insurance;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckboxClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demo.guru99.com/test/radio.html");
		driver.findElement(By.name("webform")).click();
		driver.findElement(By.name("webform")).click();
		driver.findElement(By.name("webform")).click();

	}

}
