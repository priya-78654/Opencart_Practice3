package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	//Constructor
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	
	//Locators
	@FindBy(xpath="//input[@id='input-firstname']") 
	WebElement firstName;
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement lastName;
	@FindBy(xpath="//input[@id='input-email']")
	WebElement email;
	@FindBy(xpath="//input[@id='input-password']")
	WebElement pass;
	@FindBy(xpath="//input[@name='agree']")
	WebElement privacyPolicy;
	@FindBy(xpath="//button[normalize-space()='Continue']")
	WebElement btnContinue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgCapture;
	
	
	//Action Methods
	public void setFirstName(String fname) {
		firstName.sendKeys(fname);
	}
	public void setLastName(String lname) {
		lastName.sendKeys(lname);
	}
	public void setEmail(String emailname) {
		email.sendKeys(emailname);
	}
	public void setPassword(String Pass) {
		pass.sendKeys(Pass);
	}
	public void checkPrivacyPolicy() {
		privacyPolicy.click();
	}
	public void clickContinu() {
		btnContinue.click();
	}
	
	public String getConfirmMsg() {
		try {
			return (msgCapture.getText());
		}catch(Exception e) {
			return(e.getMessage());
		}
	}
}
