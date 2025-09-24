package project5.testBase;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class Base2 {
	
	public WebDriver driver;
	public Logger logger;
	
	@BeforeTest
	@Parameters({"Browser"})
	public void setup(String browserName) {
		
		logger = LogManager.getLogger();
		
		switch(browserName.toLowerCase()) {
			case "chrome": driver = new ChromeDriver(); System.out.println("chrome"); break;
			case "firefox": driver = new FirefoxDriver(); System.out.println("Fire"); break;
			case "edge" : driver = new EdgeDriver(); break;
			case "chromeheadless":
				ChromeOptions options=new ChromeOptions();
				options.addArguments("headless");
				driver = new ChromeDriver(options);
				driver.manage().window().setSize(new Dimension(1440,900));
				break;
			default: System.out.println("Browser not available"); return;
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
	}
	
	public String getRandomString() {				//comes from commons-lang3 library
		return RandomStringUtils.randomAlphabetic(6);
	}
	
	public String getRandomNum() {				//comes from commons-lang3 library
		return RandomStringUtils.randomNumeric(10);
	}
	
	public String getRandomAlphaNumeric() {				//comes from commons-lang3 library
		return RandomStringUtils.randomAlphabetic(4) +"@"+ RandomStringUtils.randomNumeric(4);
	}
	

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
