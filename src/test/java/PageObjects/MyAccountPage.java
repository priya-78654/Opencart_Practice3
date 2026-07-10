package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	//Constructor
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	//Locators
	@FindBy(xpath="//h1[text()='My Account']")
	WebElement msgHeading;
	  
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logoutMyaccount;
	 
    
    
	
	//Action methods
    public boolean isMyAccountExist() {
    	try {
    		return (msgHeading.isDisplayed());
    	}catch(Exception e) {
    		return false;
    	}
    	
    }
    
    public void logoutAccount() { 
		  logoutMyaccount.click(); 
	  
	  }
}
