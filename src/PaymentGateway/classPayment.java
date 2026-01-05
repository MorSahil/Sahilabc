package PaymentGateway;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class classPayment {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.guru99.com/payment-gateway/process_purchasetoy.php");
	driver.findElement(By.id("card_nmuber")).sendKeys("1111111111111111");
	Select dropdown = new Select(driver.findElement(By.name("month")));
	dropdown.selectByIndex(4);
	Select drop = new Select(driver.findElement(By.name("year")));
	drop.selectByIndex(4);
	driver.findElement(By.id("cvv_code")).sendKeys("142");
	driver.findElement(By.name("submit")).click();
	
	
	System.out.println("payment sucessfull.");
	
	

}
}
