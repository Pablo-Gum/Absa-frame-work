package WebTests;

import Commons.BassClass;
import Commons.webUtils;
import PageObjects.LoginObjects;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import java.io.IOException;

import static Commons.DataFunction.Password;
import static Commons.DataFunction.Username;

public class LogInTest extends BassClass {


    @Test
    public void Test() throws IOException, InterruptedException {
      LoginObjects login = new LoginObjects(webUtils.getWebDriver());

      login.LoginPage();

    }
}
