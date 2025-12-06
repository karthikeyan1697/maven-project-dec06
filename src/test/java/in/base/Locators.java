package in.base;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Locators extends BaseClass {
	public WebElement getTxtname() {
		return txtname;
	}

	public void setTxtname(WebElement txtname) {
		this.txtname = txtname;
	}

	public WebElement getTxtemail() {
		return txtemail;
	}

	public void setTxtemail(WebElement txtemail) {
		this.txtemail = txtemail;
	}

	public WebElement getPhone() {
		return phone;
	}

	public void setPhone(WebElement phone) {
		this.phone = phone;
	}

	public WebElement getAddress() {
		return address;
	}

	public void setAddress(WebElement address) {
		this.address = address;
	}

	public WebElement getGender() {
		return gender;
	}

	public void setGender(WebElement gender) {
		this.gender = gender;
	}

	public WebElement getDays() {
		return days;
	}

	public void setDays(WebElement days) {
		this.days = days;
	}

	public WebElement getDrop() {
		return drop;
	}

	public void setDrop(WebElement drop) {
		this.drop = drop;
	}

	public  Locators() {
		PageFactory.initElements(driver,this);
	}
	@FindBy(id="name")
	private WebElement txtname;
	
	@FindBy(id="email")
	private WebElement txtemail;
	
	@FindBy(id="phone")
	private WebElement phone;
	
	@FindBy(id="textarea")
	private WebElement address; 
	
	@FindBy(id="male")
	private WebElement gender;
	
	@FindBy(id="sunday")
	private WebElement days;
	
	@FindBy(id="country")
	private WebElement drop;
	
	@FindBy(id="Colors:")
	private WebElement colors;
	
	

	public WebElement getColors() {
		return colors;
	}

	public void setColors(WebElement colors) {
		this.colors = colors;
	}
}
