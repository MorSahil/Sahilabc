package GetTitle;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/buttons");
		
		//WebElement click = driver.findElement(By.xpath("//button[@id='rightClickBtn']"));
		//Actions action = new Actions(driver);
		//action.contextClick(click).perform();
		
		//WebElement click = driver.findElement(By.xpath("//button[@id='doubleClickBtn']"));
		//Actions action = new Actions(driver);
		//action.doubleClick(click).perform();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='Click Me']")).click();
		
	
		
		
	
		
		
		

	}

}
