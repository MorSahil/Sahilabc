package SeleniumTest;

import org.openqa.selenium.edge.EdgeDriver;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EdgeDriver abc = new EdgeDriver();
		abc.get("https://www.youtube.com/");
		
		abc.manage().window().fullscreen();
	
		abc.close();
		
		

	}

}
