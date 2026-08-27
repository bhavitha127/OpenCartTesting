package TestBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@Parameters({"os","browser"})
	@BeforeMethod(groups = {"Sanity","Regression","Master"})
	public void setup(String os,String br) throws IOException {
		logger = LogManager.getLogger(this.getClass());
		
		//loading config properties first
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();
			//String os = p.getProperty("os");
			//os
			if(os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("linux")) {
				capabilities.setPlatform(Platform.LINUX);
			}
			else if(os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			}
			else {
				System.out.println("no matching os found");
				return ;
			}

		    // Browser
		    if(br.equalsIgnoreCase("chrome")) {
		        capabilities.setBrowserName("chrome");
		    }
		    else if(br.equalsIgnoreCase("edge")) {
		        capabilities.setBrowserName("MicrosoftEdge");
		    }
		    else if(br.equalsIgnoreCase("firefox")) {
		        capabilities.setBrowserName("firefox");
		    }
		    else {
		        System.out.println("Invalid browser");
		        return;
		    }
			driver = new RemoteWebDriver(new URL("http://192.168.0.113:4444"),capabilities);
			
			
		}
		
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
		switch(br) {
			case "chrome":
				  driver = new ChromeDriver();
				  break;
			case "edge":
				  driver = new EdgeDriver();
				  break;
			case "firefox":
				  driver = new FirefoxDriver();
				  break;
			default:
				System.out.println("Invalid browser");
				break;
		}
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get(p.getProperty("appURL"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.titleContains("Your Store"));
		System.out.println("URL: " + driver.getCurrentUrl());
	    System.out.println("Title: " + driver.getTitle());
	
		
	}
	
	
	public String randomString( ) {
		 @SuppressWarnings("deprecation")
		 String generatedString = RandomStringUtils.randomAlphabetic(5);
		 return generatedString;
	 }
	 public String randomNumber( ) {
		 @SuppressWarnings("deprecation")
		 String generatedNumber = RandomStringUtils.randomNumeric(10);
		 return generatedNumber;
	 }
	public String randomAlphaNumeric( ) {
		 @SuppressWarnings("deprecation")
		 String generatedalphanum = RandomStringUtils.randomAlphanumeric(5);
		 return generatedalphanum;
	 }
	
	
	@AfterMethod(groups = {"Sanity","Regression","Master"})
	public void tearDown() {
		driver.quit();
	}


	public String captureScreen(String tname) throws IOException {
		// TODO Auto-generated method stub
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		String targetFilePath=System.getProperty("user.dir")+"\\Screenshot\\"+tname+"_"+timeStamp+".png";
		File targetFile=new File(targetFilePath);
		sourceFile.renameTo(targetFile);		
		return targetFilePath;
	}
	

}
