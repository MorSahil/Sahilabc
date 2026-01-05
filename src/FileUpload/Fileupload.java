package FileUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fileupload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.guru99.com/test/upload/");
		driver.findElement(By.name("uploadfile_0")).sendKeys("C:\\Users\\SAHIL MOR\\Desktop\\Sahil_Mor_QA_Resume1.docx");
		driver.findElement(By.cssSelector("#emailwindow > form > ul > li > center > span")).click();
		driver.findElement(By.id("submitbutton")).click();
		

	}

}
