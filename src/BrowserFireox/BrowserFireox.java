package BrowserFireox;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFireox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FirefoxDriver sahil = new FirefoxDriver();
		sahil.get("https://demo.guru99.com/V1/index.php");
		sahil.manage().window().maximize();
		
		sahil.findElement(By.name("uid")).sendKeys("abc@gmail.com");
		sahil.findElement(By.name("password")).sendKeys("abc12");
		sahil.findElement(By.name("btnLogin")).click();
		
		sahil.quit();
		

	}

}
