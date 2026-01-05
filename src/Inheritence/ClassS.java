package Inheritence;

import org.openqa.selenium.chrome.ChromeDriver;

public class ClassS {
	
	public void openyoutube() {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com");	
		driver.close();
	}
	
	public void openfacebook() {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		
	driver.close();
	}
	
	public void openinstagram() {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com");
		
	driver.close();
		
		
	}
	
	

}
