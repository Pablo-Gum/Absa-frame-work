package Commons;

import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class webUtils {

    //Declaration Of variables
    public static WebDriver driver;
    public static WebDriver getWebDriver(){
        return driver;
    }

    public static void setDriver(String browser){
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver= new ChromeDriver();
                break;

            case "firefox" :
                WebDriverManager.firefoxdriver().setup();
                driver =  new FirefoxDriver();
                break;

            case "edge" :
                WebDriverManager.edgedriver().setup();
                driver =  new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser" + browser);

        }
        driver.manage().window().maximize();
    }

    public static void navigateToUrl(String url){
        driver.manage().deleteAllCookies();
        driver.get(url);
    }



}

