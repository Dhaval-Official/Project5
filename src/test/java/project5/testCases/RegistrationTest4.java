package project5.testCases;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import project5.testBase.Base2;

public class RegistrationTest4 extends Base2{

	@Test
	public void verify_registration() {
		
		logger.info("****Starting Registration Test****");
		
		HomePage hm4 = new HomePage(driver);
		
		logger.info("****Clicking my account Test****");
		hm4.clickMyAccount();
		
		logger.info("****Clicking register link Test****");
		hm4.clickRegister();
		
		RegistrationPage rg4 = new RegistrationPage(driver);
		
		logger.info("****Entering Registraton Details Test****");
		rg4.setFirstName(getRandomString().toUpperCase());
		rg4.setlastName(getRandomString().toUpperCase());
		rg4.setEmail(getRandomString()+""+"@gmal4.1.com");
		rg4.setContact(getRandomNum());
		String pwdtemp = getRandomAlphaNumeric();
		rg4.setpwd(pwdtemp);
		rg4.setpwdConfrimation(pwdtemp);
		rg4.checkPolicy();
		rg4.clickContinue();
		
		String Actualmsg = rg4.getConfirmationMsg();

		logger.info("****Verify Account Created Test****");
		if (Actualmsg.equalsIgnoreCase("Your Account Has Been Created!")) {
			AssertJUnit.assertTrue(true);
		} else {
			System.out.println("Test Failed");
			AssertJUnit.fail();
		}
					
	}
}
