package TestCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegistrationPage;
import PageObjects.HomePage;

public class TC001_AccountRegistration extends BaseClass{

	@Test(groups={"Regression", "Master"})
	public void verify_account() {
		//Calling homepage elements
		logger.info("*******Starting TC001_AccountRegistrationPage********");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegisterLink();
		
		//Calling Registration page elements
		AccountRegistrationPage arp = new AccountRegistrationPage(driver);
		arp.setFirstName(RandomString().toUpperCase());
		arp.setLastName(RandomString().toUpperCase());
		arp.setEmail(RandomString() + "@gmail.com");
		arp.setPassword(Alphanumerics());
		arp.checkPrivacyPolicy();
		arp.clickContinu();
		String confrmg = arp.getConfirmMsg();
		if(confrmg.equalsIgnoreCase("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}
		
		}catch(Exception e) {
			logger.error("Test Failed");
			//logger.debug("Debug logs");
			Assert.fail();
		}
		logger.info("********Finished TC001_AccountRegistartionPage**********");
	}
	
}
