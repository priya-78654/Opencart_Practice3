package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	//Construtor
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	//Locators
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement myAccountlink;
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement registerLink;
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement login;
	
	//Action methods
	public void clickMyAccount() {
		myAccountlink.click();
	}
	public void clickRegisterLink() {
		registerLink.click();
	}
	public void clickLogin() {
		login.click();
	}
}
