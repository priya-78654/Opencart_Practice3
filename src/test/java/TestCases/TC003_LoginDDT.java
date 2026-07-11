package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import Utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{
    @Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="Datadriven")
	public void verify_loginDDT(String email, String pwd, String exp) {
		logger.info("****** Starting TC003_LoginDDT");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
			
		//Invoking login page
		LoginPage lp = new LoginPage(driver);
		lp.Setloginemail(email);
		lp.Setloginpassword(pwd);
		lp.loginBtns();
			
		
		//Myaccount page
	    MyAccountPage map = new MyAccountPage(driver);
		boolean confirmMsg = map.isMyAccountExist();
		
		if(exp.equalsIgnoreCase("Valid")) {
			if(confirmMsg==true) {
				Assert.assertTrue(true);
				map.logoutAccount();
			}else {
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid")) {
			if(confirmMsg==true) {
				map.logoutAccount();
				Assert.assertTrue(false);
				
			}else {
				Assert.assertTrue(true);
			}
		}
		
		}catch(Exception e) {
			Assert.fail();
		}	
		
			logger.info("****** Finished TC003_LoginDDT");
		}
}
