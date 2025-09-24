package project5.testCases;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import project5.testBase.Base3;
import project5.utilities.DataProviders;

public class LoginDataDrivenTest extends Base3{

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups = {"Regression"})
	public void verify_loginDDT(String userName, String password, String expResult) {
		
		logger.info("************************************************************************Clicking on Login");
		HomePage hm6 = new HomePage(driver);
		
		hm6.clickMyAccount();
		hm6.clickLogin();
		
		
		logger.info("************************************************************************Entering Login Details");
		LoginPage lp = new LoginPage(driver);
		
//DataDriven Changes are made here
		
		lp.setEmail(userName);
		lp.setPassword(password);
		lp.clickLoginBtn();
		
		
		logger.info("************************************************************************Verifying Logged In in Account Page");
		MyAccountPage ap = new MyAccountPage(driver);
		
		boolean targetPage = ap.isMyAccountExist();
		
/*
 * Verifying Logic
 * 
 * Data Invalid: Login success 	-> case Fail
 * 				 Login Fail		-> case Pass
 * 
 * Data Valid:	 Login success 	-> case Pass
 * 				 Login Fail		-> case Fail
 * 
 * */
		
		logger.info("******Verification of Invalid Data******");
		if(expResult.equalsIgnoreCase("invalid")) {
			if(targetPage) {
				ap.clickLogoutBtn();
				AssertJUnit.assertTrue(false);
			} else {
				AssertJUnit.assertTrue(true);
			}
		}
		
		
		logger.info("******Verification of Valid Data******");
		if(expResult.equalsIgnoreCase("valid")) {
			if(targetPage) {
				ap.clickLogoutBtn();
				AssertJUnit.assertTrue(true);
			} else {
				AssertJUnit.assertTrue(false);
			}
		}
		
		
		
		logger.info("************************************************************************Logged Out");
		
		
	}
	
	
}
