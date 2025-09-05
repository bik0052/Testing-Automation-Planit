package com.planit.tests.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    private static synchronized ExtentReports getExtent(){
        if (extent == null){
            try{
                String reportDir = "target/extent";
                Files.createDirectories(Paths.get(reportDir, "screenshots"));
                ExtentSparkReporter spark = new ExtentSparkReporter(reportDir + "/extent-report.html");
                spark.config().setDocumentTitle("Planit Automation Report");
                spark.config().setReportName("Selenium + TestNG");
                spark.config().setTheme(Theme.STANDARD);
                extent = new ExtentReports();
                extent.attachReporter(spark);
            } catch (Exception e){
                e.printStackTrace();
            }
        }
        return extent;
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest t = getExtent().createTest(result.getMethod().getMethodName());
        test.set(t);
    }

    @Override
    public void onTestSuccess(ITestResult result) { test.get().pass("Passed"); }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
        Object instance = result.getInstance();
        try {
            WebDriver driver = (WebDriver) instance.getClass().getMethod("getDriver").invoke(instance);
            if (driver != null) {
                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                String fileName = "target/extent/screenshots/" + result.getMethod().getMethodName() + ".png";
                Files.write(Paths.get(fileName), png);
                test.get().addScreenCaptureFromPath(fileName);
            }
        } catch (Exception e) {
            // ignore
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) { test.get().skip("Skipped"); }

    @Override
    public void onFinish(ITestContext context) {
        getExtent().flush();
    }
}
