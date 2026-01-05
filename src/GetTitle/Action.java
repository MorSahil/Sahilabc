package GetTitle;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	driver.get("https://hoover.com/");
	Actions abc = new Actions(driver);
	WebElement def = driver.findElement(By.xpath("//magnet-element[@class='menu__item text-sm-lg flex items-center font-medium z-2 relative cursor-pointer']"));
	abc.moveToElement(def).build().perform();
		
	}

}
