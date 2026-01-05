package Inheritence;

import org.openqa.selenium.WebDriver;

public class ClassB extends ClassA {
	public WebDriver driver;
	public String Url= "https://www.facebook.com";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ClassA abc = new ClassA(); 
		abc.openbrowser();
	}
	

}
