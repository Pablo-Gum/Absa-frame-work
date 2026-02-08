package Commons;

import PageObjects.LoginObjects;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.codoid.products.fillo.Recordset;
import com.google.common.io.Files;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.JsonNode;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Base64;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import static org.apache.maven.artifact.ArtifactScopeEnum.test;

public class BassClass extends webUtils{
    //Declaration Of variables & Objects
    public ExcelReader data = new ExcelReader();
    webUtils utils = new webUtils();
    protected String Url,browser;
    protected ExtentTest node;
    protected Properties prop;
    protected FileInputStream ip;
    protected static  ExtentReports repo;
    LoginObjects loginObj;

    /****************************************************************
     Function description: gets the constant data from the properties file
     *************************************************************/

    public void getProperties() throws IOException {
        prop = new Properties();
        ip = new FileInputStream("src/main/resources/Configurations/Config.properties");
        prop.load(ip);
    }
    /******************************************************************v
     Function description: Initializes the Extent Report
     ******************************************************************/
    @BeforeSuite
    public void setUpbeforeTest() throws IOException {
        getProperties();
        Url = prop.getProperty("URL");
        browser = prop.getProperty("Browser");
        webUtils.setDriver(browser);
        webUtils.navigateToUrl(Url);

        repo = Reporting.initializeExtentReports("Reporting/Absa_Assessment.html");
        ExtentTest test = repo.createTest("Absa_Assessment").assignAuthor("Mogau");
        node = test.createNode("MyNode");
        DataFunction.dataFunction("Login",1);

        loginObj= new LoginObjects(webUtils.getWebDriver());

    }

    /******************************************************************
     Function description: Flushes the report on to the extent report file
     *****************************************************************/
    @AfterTest
    public  void  afterTest(){
        webUtils.getWebDriver().quit();
        repo.flush();
    }
    /******************************************************************
     Function description: Encrypts the test data
     ******************************************************************/
    // Encryption Method
    public  String Encrypt(String test){
        // Encode into Base64 format
        String BasicBase64format = Base64.getEncoder().encodeToString(test.getBytes());
        return  BasicBase64format;
    }
    /******************************************************************
     Function description: decrypts the encrypted data
     ****************************************************************/
    // Decryption Method
    public String Decrypt(String test){
        // decode into String from encoded format
        byte[] actualByte = Base64.getDecoder().decode(test);
        String actualString = new String(actualByte);
        return actualString;
    }
    /******************************************************************
     Function description: generate a random Phone Number
     ****************************************************************/
    public static String RandomPhoneNumber(){

        Random generator = new Random();
        int num1, num2, num3; //first three numbers
        int set2, set3;
        int[] rand= {1,2,3,4,6};
        int index = generator.nextInt(rand.length);
        num1 = 0;
        num2 = generator.nextInt(3) + 6;
        num3 = rand[index];

        set2 = generator.nextInt(643) + 100;
        set3 = generator.nextInt(8999) + 1000;
        String PhoneNumbers = ( "(" + num1 + "" + num2 + "" + num3 + ")" + "-" + set2 + "-" + set3 );
        return PhoneNumbers;
    }

    /******************************************************************
     Function description: Wait for page to fully load
     ****************************************************************/
    public static void waitForPageToLoad(WebDriver driver, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));

        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete");
            }
        });
    }

    public static void takeScreenshot(WebDriver driver, String pageName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File dest = new File("screenshots/" + pageName + "_" + timestamp + ".png");

            dest.getParentFile().mkdirs();
            Files.copy(src.toPath().toFile(), (OutputStream) dest.toPath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}






