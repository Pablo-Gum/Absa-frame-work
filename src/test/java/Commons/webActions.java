package Commons;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.Keys;

import java.time.Duration;

public class webActions {

    // Click Method
    public void ClickObject(WebElement element,   WebDriver driver){
        try
        {
            if (element.isDisplayed())
            {
                Wait<WebDriver> wait = new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(5))
                        .pollingEvery(Duration.ofMillis(1000))
                        .ignoring(WebDriverException.class);
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
            }
        } catch (Exception e){
            System.out.println(element + "Not found");
        }


    }

    // Select Method
    public void SelectObject(WebElement selectElement,   WebDriver driver, String selectBy, Object selectValue){
        try {
            if (selectElement.isDisplayed())
            {
                Wait<WebDriver> wait = new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(5))
                        .pollingEvery(Duration.ofMillis(1000))
                        .ignoring(WebDriverException.class);
                wait.until(ExpectedConditions.elementToBeClickable(selectElement));

                Select select = new Select(selectElement);
                switch(selectBy.toLowerCase()){

                    case " index" :
                        select.selectByIndex((Integer)selectValue);
                        break;

                    case "visibletext":
                        select.selectByVisibleText((String)selectValue);
                        break;

                    case "value" :
                        select.selectByValue((String)selectValue);
                        break;


                }
            }



        }catch (Exception e){
            System.out.println(selectElement + "Not Found");
        }
    }


    public void EnterValue(WebElement textBox,  WebDriver driver, String data){
        try {
            if (textBox.isDisplayed()) {
                Wait<WebDriver> wait = new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(2))
                        .pollingEvery(Duration.ofMillis(500))
                        .ignoring(WebDriverException.class);
                wait.until(ExpectedConditions.elementToBeClickable(textBox));

                textBox.clear();
                textBox.sendKeys(data);
                textBox.sendKeys(Keys.TAB);
                textBox.sendKeys(Keys.ENTER);
            }
        } catch (Exception e){
            System.out.println(textBox +"Not Found");
        }
    }

    // SendKeys Method
    public void SendKeys(WebElement textBox,  WebDriver driver, String data){
        try {
            if (textBox.isDisplayed()) {
                Wait<WebDriver> wait = new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(5))
                        .pollingEvery(Duration.ofMillis(1000))
                        .ignoring(WebDriverException.class);
                wait.until(ExpectedConditions.elementToBeClickable(textBox));

                textBox.clear();
                textBox.sendKeys(data);
            }
        } catch (Exception e){
            System.out.println(textBox +"Not Found");
        }
    }

    // Explicit_Wait Method
    public void Explicit_Wait(WebElement element,  WebDriver driver,String waitType){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
        switch(waitType.toUpperCase()){
            case "ELEMENT_VISIBLE":
                wait.until(ExpectedConditions.visibilityOfAllElements(element));
                break;
            case "ELEMENT_CLICKABLE":
                wait.until(ExpectedConditions.elementToBeClickable(element));
                break;

        }

    }

    // Implicit_wait Method
    public void Implicitly_Wait(WebElement element,  WebDriver driver) throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        Thread.sleep(2000);
    }

}

