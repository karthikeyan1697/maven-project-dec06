package in.base;

import org.openqa.selenium.WebDriver;

public class Automation extends BaseClass{
	public static void main(String[] args) {
		WebDriver driver = chromeBrowser();
		
		urlLaunch("https://testautomationpractice.blogspot.com/");
		
		getTitle();
		
		currentUrl();
		
		Locators l = new Locators();
		
		sendKeys(l.getTxtname(), "karthik");
		sendKeys(l.getTxtemail(), "123@gmail.com");
		sendKeys(l.getPhone(), "1222222223");
		sendKeys(l.getAddress(), "123456789");
		l.getGender().click();
		l.getDays().click();
		
		
		//byIndex(l.getDrop(), 2);
		byValue(l.getDrop(), "australia");
		//byVtext(l.getDrop(), "Brazil");
		

		
		
	
		
		
	//	quit();
	}
		
	}


