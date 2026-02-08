package PageObjects;

import Commons.Reporting;
import Commons.webActions;
import PageRepo.LoginRepo;
import com.aventstack.extentreports.ExtentTest;
import com.codeborne.selenide.commands.Click;
import org.apache.commons.math3.analysis.function.Exp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static Commons.BassClass.waitForPageToLoad;
import static Commons.Reporting.navigateAndReport;

public class LoginObjects  {

    private static final Logger log = LogManager.getLogger(LoginObjects.class);
    WebDriver driver;
    LoginRepo logRepoObj;

    public LoginObjects(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
        logRepoObj =new LoginRepo(driver);

    }

    public void LoginPage() throws InterruptedException {
        logRepoObj.Useremail.sendKeys("standard_user");
        logRepoObj.Password.sendKeys("secret_sauce");
        logRepoObj.LoginBtn.click();
        Thread.sleep(300);
        logRepoObj.filterDecs.click();

        String pricelist="";


        logRepoObj.Price.getText();

        System.out.println( pricelist);


    }


}

