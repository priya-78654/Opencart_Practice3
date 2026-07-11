package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass{

	@Test(groups={"Sanity", "Master"})
	public void verify_logindetails() {
		logger.info("****** Starting TC002_LoginTest");
		try {
	HomePage hp = new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
		
	//Invoking login page
	LoginPage lp = new LoginPage(driver);
	lp.Setloginemail(p.getProperty("email"));
	lp.Setloginpassword(p.getProperty("password"));
	lp.loginBtns();
		
	
	//Myaccount page
    MyAccountPage map = new MyAccountPage(driver);
	boolean confirmMsg = map.isMyAccountExist();
	Assert.assertTrue(confirmMsg);
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("****** Finished TC002_LoginTest");
	}
	
}
