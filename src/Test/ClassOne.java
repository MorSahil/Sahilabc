package Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ClassOne {
@Test(priority = 2)
	public void openyoutube(){
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver ();
		
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com");	
}

}
