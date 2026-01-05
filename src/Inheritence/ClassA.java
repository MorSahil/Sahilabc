package Inheritence;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassA {
	public WebDriver driver;
	public String URL = "https://www.facebook.com";
	public void openbrowser() {
		
	ChromeDriver driver = new ChromeDriver();
	driver.get(URL);
	driver.close();

	}
}
