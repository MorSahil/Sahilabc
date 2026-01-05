package GetTitle;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetTilte {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demo.guru99.com/telecom/addcustomer.php");
		
		//driver.getPageSource();
		
		String abc =driver.getPageSource();
		System.out.println(abc);
		
		
		
		//driver.getCurrentUrl();
		
		//String abc = driver.getCurrentUrl();
		
		//System.out.println(abc);
		
		//String abc = driver.getTitle();
		
		//System.out.println(abc);
		

	}

}
