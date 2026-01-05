package GetTitle;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionDragDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		Actions action = new Actions(driver);
        WebElement drag
            = driver.findElement(By.xpath("//body/section[@id='g-container-main']/div[@class='g-grid']/div[@class='g-block size-75']/main[@id='g-mainbar']/div[@class='g-grid']/div[@class='g-block size-100']/div[@class='g-content']/div[@class='platform-content row-fluid']/div[@class='span12']/div[@class='item-page']/div[@id='products']/div[@class='ui-widget-content']/ul/li[2]/a[1]"));
        WebElement drop
            = driver.findElement(By.id("amt7"));
        
        WebElement drage
        = driver.findElement(By.xpath("//a[contains(text(),'BANK')]"));
        WebElement drope
        = driver.findElement(By.xpath("//ol[@id='bank']//li[@class='placeholder']"));

        WebElement draging
        = driver.findElement(By.xpath("//a[contains(text(),'SALES')]"));
    WebElement droping
        = driver.findElement(By.xpath("//ol[@id='loan']//li[@class='placeholder']"));
    
    WebElement dragiing
    = driver.findElement(By.xpath("//body/section[@id='g-container-main']/div[@class='g-grid']/div[@class='g-block size-75']/main[@id='g-mainbar']/div[@class='g-grid']/div[@class='g-block size-100']/div[@class='g-content']/div[@class='platform-content row-fluid']/div[@class='span12']/div[@class='item-page']/div[@id='products']/div[@class='ui-widget-content']/ul/li[4]/a[1]"));
    WebElement dropiing
    = driver.findElement(By.xpath("//ol[@id='amt8']//li[@class='placeholder']"));
        
    action.dragAndDrop(drag, drop);
    action.dragAndDrop(drage, drope);
    action.dragAndDrop(draging, droping);
    action.dragAndDrop(dragiing, dropiing).perform();

	}

}
