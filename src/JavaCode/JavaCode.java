package JavaCode;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scroll down by 500 pixels (positive Y value)
		js.executeScript("window.scrollBy(0,400);");
		js.executeScript("window.scrollBy(0,-400);");
		
		
		
		//js.executeScript("window.scrollBy(0, 500);");
		// Scroll up by 500 pixels (negative Y value)
		//js.executeScript("window.scrollBy(0, -500);");


	}

}
