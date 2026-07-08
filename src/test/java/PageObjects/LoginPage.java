package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	//Constructor
	public LoginPage(WebDriver driver) {
		super(driver);	
	}
	
	//Locators
	@FindBy(xpath="//input[@id='input-email']")
	WebElement loginEmail;
	@FindBy(xpath="//input[@id='input-password']")
	WebElement loginPassword;
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement loginBtn;
	
	//Action Methods
	public void Setloginemail(String loginemail) {
		loginEmail.sendKeys(loginemail);
	}
	
	public void Setloginpassword(String loginpassword) {
		loginPassword.sendKeys(loginpassword);
	}
	
	public void loginBtns() {
		loginBtn.click();
	}

}
