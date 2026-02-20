package Pages;

import Commons.PageUtils;
import Commons.Reporting;
import Commons.webActions;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import static Commons.webUtils.driver;

public class LoginPage extends webActions {


    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }

    @FindBy(xpath = "//*[@id='user-name']")
    WebElement Useremail;

    @FindBy(xpath = "//*[@id='password']")
    WebElement password;


    @FindBy(xpath = "//*[@id='login-button']")
    WebElement LoginBtn;


    @FindBy(xpath = "//*[contains(@class,'product_sort_container')]//option[contains(.,'Name (Z to A)')]")
    WebElement filterDecs;

    @FindBy(xpath = "//*[contains(@class,'inventory_item_price')]")
    WebElement productPrice;


    public void loginPage(String Username,String Password,ExtentTest test) throws InterruptedException {
        PageUtils.waitForPageToLoad(driver, 30);
        SendKeys(Useremail,driver,Username);
        Implicitly_Wait(password, driver);
        SendKeys(password,driver,Password);
        Implicitly_Wait(LoginBtn, driver);
        ClickObject(LoginBtn,driver);
        Implicitly_Wait(filterDecs, driver);
        ClickObject(filterDecs,driver);


        Reporting.navigateAndReport(driver, test, "screenname");



    }
}
