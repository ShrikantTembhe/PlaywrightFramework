package com.qa.opencart.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.qa.opencart.factory.PlaywrightFactory;

public class TestNGListeners implements ITestListener {

	ExtentReports extent = ExtentReporter.generateHtmlReport();

	// creates Test_Entry in html report.
	ExtentTest test;

	// ThreadLocal for parallel executions:
	ThreadLocal<ExtentTest> threadLocal = new ThreadLocal<ExtentTest>();

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);

		// get extenttest object to create entry by ExtentReports class.
		test = extent.createTest(result.getMethod().getMethodName());

		// Parallel executions happens.
		threadLocal.set(test);

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);

		threadLocal.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);

		String methodName = result.getMethod().getMethodName();
		System.out.println("Test Failed: " + methodName + " - Capturing screenshot...");

		// Playwright Conversion:
		// 1. No need for reflection to get 'driver'.
		// 2. Access the thread-local Playwright Page via PlaywrightFactory.getPage()
		// implicitly in takeScreenshot.
		String filePath = null;
		try {
			// Call the static Playwright utility to capture the screenshot
			filePath = PlaywrightFactory.takeScreenshot(methodName);
		} catch (Exception e) {
			System.out.println("Error during screenshot capture utility call.");
			e.printStackTrace();
		}

		// Attach the screenshot to the Extent Report
		ExtentTest test = threadLocal.get();
		if (filePath != null && test != null) {
			// Extent Report method to attach the screenshot from the file path
			test.addScreenCaptureFromPath(filePath, "Failure Screenshot: " + methodName);
			System.out.println("Screenshot successfully attached to Extent Report.");
		} else {
			System.err
					.println("Could not attach screenshot to report. FilePath: " + filePath + ", ExtentTest: " + test);
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);

		threadLocal.get().skip(result.getThrowable());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);

		extent.flush();
	}

}
