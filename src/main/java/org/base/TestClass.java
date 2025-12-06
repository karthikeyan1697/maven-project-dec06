package org.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestClass extends BaseClass {
	public static void main(String[] args) {
		 WebDriver driver =ChromeBrowser();
		 
		 UrlLaunch("https://www.instagram.com");
		 
		 implicitlyWait(10);
		 
		WebElement username = driver.findElement(By.name("username"));
		sendkeys(username,"karthik");
		
		WebElement password = driver.findElement(By.name("password"));
		 sendkeys(password,"12345");
		 
		WebElement login= driver.findElement(By.name("submit"));
		 click(login);
		 
		  
		  quit();
	}

}
