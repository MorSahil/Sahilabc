package BrowserFireox;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.navigate().to("https://demo.guru99.com/test/upload/");
		driver.findElement(By.id("uploadfile_0")).sendKeys("C:\\Users\\SAHIL MOR\\Desktop\\Sahil_Mor_QA_Resume.pdf");
		
		
		
		//Code for back/forward and refresh
		//driver.navigate().back();
		//driver.navigate().forward();
		//driver.navigate().refresh();
		
		//Actions action = new Actions(driver);
		//WebElement Drag = driver.findElement(By.xpath("//body/section[@id='g-container-main']/div[@class='g-grid']/div[@class='g-block size-75']/main[@id='g-mainbar']/div[@class='g-grid']/div[@class='g-block size-100']/div[@class='g-content']/div[@class='platform-content row-fluid']/div[@class='span12']/div[@class='item-page']/div[@id='products']/div[@class='ui-widget-content']/ul/li[2]/a[1]"));
        
		//WebElement drop = driver.findElement(By.id("amt7"));
		
		//action.dragAndDrop(Drag, drop).perform();
		
		
		
		
		//For Scrol up and Scrol down code: -
		//driver.executeScript("window.scrollBy(0,1000);");
		//driver.executeScript("window.scrollBy(0,-1000)");
		
		
		
		// For hover use below code: -
		//WebElement abc = driver.findElement(By.linkText("Forgotten password?"));
	      //Actions act = new Actions(driver);
	      //act.moveToElement(abc).perform();
		
		
		
	}

}
