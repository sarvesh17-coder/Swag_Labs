package com.comCast.swagLabs.listeners;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comCast.swagLabs.baseClass.baseClassImplementation;

public class listenersImplementation implements ITestListener,ISuiteListener{
     
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		Date date = new Date();
		String nd=date.toString().replaceAll(":", "_").replaceAll(" ", "_");
		spark = new ExtentSparkReporter("./Advance_report/report"+nd+".html");
		spark.config().setDocumentTitle("Advamce Report Swag Labs");
		spark.config().setReportName("Swag Labs Report");
		spark.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Window");
		report.setSystemInfo("Browser", "Chrome");
		
		Reporter.log("Report Configuration",true);
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
		
		Reporter.log("Report backup",true);
	}

	@Override
	public void onTestStart(ITestResult result) {
		String testscriptname = result.getMethod().getMethodName();
		test=report.createTest(testscriptname);
		test.log(Status.INFO, "======>"+testscriptname+" Execution Started <======");
		Reporter.log("====="+testscriptname+" Execution Started =====",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testscriptname=result.getMethod().getMethodName();
		test.log(Status.PASS, "======>"+testscriptname+" Execution Success <======");
		Reporter.log("===== "+testscriptname+" Execution succcess =====",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Date date = new Date();
		String nd=date.toString().replaceAll(":", "_").replaceAll(" ", "_");
		String testscriptname=result.getMethod().getMethodName();
		test.log(Status.FAIL, "======>"+testscriptname+" Execution Failure <=====");
		Reporter.log("====="+testscriptname+" Execution Failure =====",true);
		TakesScreenshot ts=(TakesScreenshot)baseClassImplementation.sdriver;
		String src = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(src,testscriptname+nd);
		
		
//		TakesScreenshot ts=(TakesScreenshot)baseClassImplementation.sdriver;
//		File src = ts.getScreenshotAs(OutputType.FILE);
//		File des = new File("./Screenshot/"+testscriptname+".png");
//		try {
//			FileHandler.copy(src, des);
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testscriptname=result.getMethod().getMethodName();
		test.log(Status.SKIP, "======>"+testscriptname+" Execution Skipped <=====");
		Reporter.log("====="+testscriptname+" Execution Skipped =====",true);
	}
	
}