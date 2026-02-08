package PageRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class LoginRepo {
    public LoginRepo(WebDriver driver){
        PageFactory.initElements(driver,this);
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,10),this);
    }

   @FindBy(xpath ="//*[@id='user-name']")
    public WebElement Useremail;

    @FindBy(xpath="//*[@id='password']")
    public WebElement Password;


    @FindBy(xpath="//*[@id='login-button']")
    public WebElement LoginBtn;


    @FindBy(xpath="//*[contains(@class,'product_sort_container')]//option[contains(.,'Name (Z to A)')]")
    public WebElement filterDecs;

    @FindBy(xpath = "//*[contains(@class,'inventory_item_price')]")
    public WebElement Price;


}
