package Commons;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.model.Media;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Base64;

public class Reporting {
    /******************************************************************
     Function description: Initialize extent report
     ****************************************************************/
    public static ExtentReports initializeExtentReports(String ReportName) {
        ExtentReports extent =  new ExtentReports();
        ExtentSparkReporter spark = new ExtentSparkReporter(ReportName);


        extent.attachReporter(spark);
        return extent;

    }
    /******************************************************************
     Function description: CaptureScreenshot
     ****************************************************************/
    public static Media CaptureScreenShot(WebDriver driver) throws IOException {
        File sFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        byte [] fileContent = FileUtils.readFileToByteArray(new File(String.valueOf(sFile)));
        String endcodedString = Base64.getEncoder().encodeToString(fileContent);
        return MediaEntityBuilder.createScreenCaptureFromBase64String(endcodedString).build();
    }

    public static void addScreenshotToReport(
            WebDriver driver,
            ExtentTest test,
            String message
    ) {
        String base64 = ScreenshotUtils.getBase64Screenshot(driver);

        test.info(message,
                MediaEntityBuilder
                        .createScreenCaptureFromBase64String(base64)
                        .build());
    }

    public static void navigateAndReport(WebDriver driver,ExtentTest test,String pageName) {
        //driver.get(url);
        PageUtils.waitForPageToLoad(driver, 30);

        ReportUtils.addScreenshotToReport(
                driver,
                test,
                pageName + " page loaded"
        );
    }
}
