package WebTests;

import Commons.BassClass;
import org.testng.annotations.Test;

import java.io.IOException;

import static Commons.DataFunction.Password;
import static Commons.DataFunction.Username;

public class LogInTest extends BassClass {


    @Test
    public void Test() throws IOException, InterruptedException {
        loginObj.loginPage(Username,Password,node);

    }
}
