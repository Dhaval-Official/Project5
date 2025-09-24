package project5.testCases;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import project5.testBase.Base3;

public class RegistrationTest5 extends Base3{

	@Test (groups = {"Sanity", "Regression"})
	public void verify_registration() {
		
		logger.info("****Starting Registration Test****");
		
		HomePage hm5 = new HomePage(driver);
		
		logger.info("****Clicking my account Test****");
		hm5.clickMyAccount();
		
		logger.info("****Clicking register link Test****");
		hm5.clickRegister();
		
		RegistrationPage rg5 = new RegistrationPage(driver);
		
		logger.info("****Entering Registraton Details Test****");
		rg5.setFirstName(getRandomString().toUpperCase());
		rg5.setlastName(getRandomString().toUpperCase());
		rg5.setEmail(getRandomString()+""+"@gmal5.1.com");
		rg5.setContact(getRandomNum());
		String pwdtemp = getRandomAlphaNumeric();
		rg5.setpwd(pwdtemp);
		rg5.setpwdConfrimation(pwdtemp);
		rg5.checkPolicy();
		rg5.clickContinue();
		
		String Actualmsg = rg5.getConfirmationMsg();

		logger.info("****Verify Account Created Test****");
		if (Actualmsg.equalsIgnoreCase("Your Account Has Been Created!")) {
			AssertJUnit.assertTrue(true);
		} else {
			System.out.println("Test Failed");
			AssertJUnit.fail();
		}
					
	}
}
