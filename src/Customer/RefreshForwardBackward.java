package Customer;

import org.openqa.selenium.chrome.ChromeDriver;

public class RefreshForwardBackward {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
	driver.navigate().to("https://demo.guru99.com/telecom/index.html");
	driver.navigate().back();
	driver.navigate().forward();
	driver.navigate().refresh();
	
	}

}


