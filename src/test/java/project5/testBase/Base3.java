package project5.testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Base3 {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties prop;
	public FileInputStream fs;
	
	@BeforeMethod (alwaysRun = true)
	@Parameters({"Browser"})
	public void setup() throws IOException {
		
		
		prop = new Properties();
		fs = new FileInputStream("./src//test//resources//data.properties");			//will connect with file
		prop.load(fs); 																					//loads the file
		
		logger = LogManager.getLogger();
		
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(prop.getProperty("baseURL"));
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
	
	public String getScreenshot(String methodName) throws IOException {
		
		//saving the screenshot
		String currentTimeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		
		//sending ss to target path
		String targetFilePath = System.getProperty(".//Project2//reports//")+"___"+methodName+"_"+currentTimeStamp+".png";
		File targetFile = new File(targetFilePath);
		FileUtils.copyFile(srcFile, targetFile);											//for FileUtils U need commons-io package
		
		return targetFilePath;
	}
	
	@AfterMethod (alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}
}
