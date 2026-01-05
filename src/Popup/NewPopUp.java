package Popup;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewPopUp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/V1/index.php");
		driver.findElement(By.name("btnLogin")).click();
		Alert abc = driver.switchTo().alert();
//		abc.accept();
		abc.dismiss();
		System.out.println(abc);
		

	}

}
