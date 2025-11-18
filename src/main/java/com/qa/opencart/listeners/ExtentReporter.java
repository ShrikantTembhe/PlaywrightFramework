package com.qa.opencart.listeners;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporter {

	public static ExtentReports generateHtmlReport() {
		// give the stream of input files.
		File fis = new File(System.getProperty("user.dir") + "\\reports\\ExtentReport.html");

		ExtentSparkReporter reporter = new ExtentSparkReporter(fis);

		// add configuration.
		reporter.config().setDocumentTitle("Automation Analysis");

		reporter.config().setReportName("Web Automation Result");

		// configure the systemInformation.
		ExtentReports extent = new ExtentReports();

		extent.attachReporter(reporter);

		extent.setSystemInfo("Tester", "Shrikant Tembhe");

		extent.setSystemInfo("Operating System", "Windows");

		extent.setSystemInfo("FrameWork Integrated", "Playwright");

		// now return extent here.
		return extent;
	}
}