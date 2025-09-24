package project5.testCases;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import project5.testBase.Base3;
import project5.utilities.Retry;

//Exact copy of RegistrationTest5 excepts it fails final account verification ON INTENT******************
public class RegistrationTest6 extends Base3{

	@Test (groups = {"Sanity", "Regression"}, retryAnalyzer=Retry.class)
	public void verify_registration() {
		System.out.println("This Line is Added");
		logger.info("****Starting Registration Test****");
		
		HomePage hm6 = new HomePage(driver);
		
		logger.info("****Clicking my account Test****");
		hm6.clickMyAccount();
		
		logger.info("****Clicking register link Test****");
		hm6.clickRegister();
		
		RegistrationPage rg6 = new RegistrationPage(driver);
		
		logger.info("****Entering Registraton Details Test****");
		rg6.setFirstName(getRandomString().toUpperCase());
		rg6.setlastName(getRandomString().toUpperCase());
		rg6.setEmail(getRandomString()+""+"@gmal6.1.com");
		rg6.setContact(getRandomNum());
		String pwdtemp = getRandomAlphaNumeric();
		rg6.setpwd(pwdtemp);
		rg6.setpwdConfrimation(pwdtemp);
		rg6.checkPolicy();
		rg6.clickContinue();
		
		String Actualmsg = rg6.getConfirmationMsg();

		logger.info("****Verify Account Created Test****");
		if (Actualmsg.equalsIgnoreCase("Your Account Has Been Created!ZZZ")) {		//This is EXPECTED fail
			AssertJUnit.assertTrue(true);
		} else {
			System.out.println("Test Failed");
			AssertJUnit.fail();
		}
					
	}
}
