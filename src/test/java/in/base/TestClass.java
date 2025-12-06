package in.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TestClass extends BaseClass {
	public static void main(String[] args) {
		
		//for(int i=0;i<5;i++) {
		WebDriver driver =chromeBrowser();
		urlLaunch("https://www.facebook.com/");
		getTitle();
		currentUrl();
		
		WebElement name = driver.findElement(By.id("email"));
		sendKeys(name,"12346");
		WebElement pass = driver.findElement(By.id("pass"));
		sendKeys(pass, "123456");
	    quit();
	   }	
	}


