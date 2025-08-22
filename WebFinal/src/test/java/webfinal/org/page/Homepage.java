package webfinal.org.page;

import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Homepage extends PageObject {

    @FindBy(id = "onetrust-accept-btn-handler")
    WebElement aceptacookies;

    @FindBy(css = ".unauthenticated-nav-bar__sign-up")
    WebElement joinNow;

    public void openUrlPrueba(String url){

        getDriver().get(url);
        getDriver().manage().window().maximize();
    }

    public void acceptCookies(){
        aceptacookies.click();
    }

    public void JoinNow(){
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(joinNow));
        joinNow.click();
    }
}