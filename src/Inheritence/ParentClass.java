package Inheritence;

import org.openqa.selenium.chrome.ChromeDriver;

public class ParentClass {
	
	ChromeDriver driver = new ChromeDriver();
	
	public void ECommerceWebsite(){
		
	
	driver.get("https://www.flipkart.com");
	driver.quit();
	}
	
	public void google() {
		ChromeDriver driver = new ChromeDriver();
	
		driver.get("https://www.google.com");
		driver.quit();
	}

	public void youtube() {
		ChromeDriver driver = new ChromeDriver();
		
	driver.get("https://www.youtube.com");
	driver.quit();
		
	}
}
