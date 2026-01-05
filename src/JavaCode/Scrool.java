package JavaCode;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrool {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	driver.get("https://www.coursera.org/");
	driver.executeScript("window.scrollBy(0,1000);");
	//js.executeScript("window.scrollBy(0,1000);");
	//js.executeScript("window.scrollBy(0,-1000);");
	
	

	}

}
