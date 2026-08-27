package Utilities;


import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import TestBase.BaseClass;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	
	public void onStart(ITestContext testContext) {
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repName = "Test-Report-" + timestamp + ".html";
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); //specific locator
		sparkReporter.config().setDocumentTitle("OpenCart Automation Report"); // Title of report
		sparkReporter.config().setReportName("OpenCart Functional Test Report"); // Name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("application","opencart");
		extent.setSystemInfo("Module","Admin");
		extent.setSystemInfo("Sub Module","Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment",  "QA");
		
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);;
		
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups",  includedGroups.toString());
			
		}
	}
	
	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups()); //to display in repo
		test.log(Status.PASS,result.getName()+" got successfully executed");
	}
	
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.FAIL,result.getName()+"got Failed");
		test.log(Status.INFO,result.getThrowable().getMessage(), null);
		try {
			String imgPath = new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		} catch(IOException e1) {
			e1.printStackTrace();
		}
	}
	
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getTestClass().getName());
		test.log(Status.SKIP, result.getName()+"got skipped");
		test.log(Status.INFO,result.getThrowable().getMessage());
		
	}
//	public void onFinish(ITestContext testContext) {
//		extent.flush(); 
//		String pathOfExtentReport =System.getProperty("user.dir")+"\\reports\\"+repName; 
//		File extentReport = new File(pathOfExtentReport); 
//		try {
//			Desktop.getDesktop().browse(extentReport.toURI());
//		}catch(IOException e) { 
//			e.printStackTrace(); 
//		}
//	}
	
	@Override
	public void onFinish(ITestContext testContext) {

	    extent.flush();

	    String pathOfExtentReport =
	            System.getProperty("user.dir") + "\\Reports\\" + repName;

	    File extentReport = new File(pathOfExtentReport);

	    System.out.println("Report path: " + extentReport.getAbsolutePath());

	    try {

	        if (extentReport.exists()) {

	            new ProcessBuilder(
	                    "cmd",
	                    "/c",
	                    "start",
	                    "chrome",
	                    extentReport.getAbsolutePath()
	            ).start();

	        } else {
	            System.out.println("Report file not found!");
	        }

	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
}
