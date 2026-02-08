package Commons;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.openqa.selenium.WebDriver;

public class ReportUtils {

    public static void addScreenshotToReport(
            WebDriver driver,
            ExtentTest test,
            String message
    ) {
        test.info(
                message,
                MediaEntityBuilder
                        .createScreenCaptureFromBase64String(
                                ScreenshotUtils.getBase64Screenshot(driver))
                        .build()
        );
    }
}
