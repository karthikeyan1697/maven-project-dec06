package org.base;


import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	public static WebDriver driver;
	public static WebDriver ChromeBrowser() {
		 driver = new ChromeDriver();
		 return driver;
	}
	public static void  UrlLaunch(String url) {
		driver.get(url);
		driver.manage().window().maximize();
	
	}
	public static void implicitlyWait(int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}
	public static void sendkeys(WebElement element,String value) {
		element.sendKeys(value);

	}
	public static void click(WebElement element) {
		element.click();

	}
	public static String currentUrl( ) {
	
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;

	}
	public static void quit() {
		driver.quit();

	}
	


	}
	


