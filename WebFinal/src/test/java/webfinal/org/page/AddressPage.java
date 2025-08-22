package webfinal.org.page;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddressPage extends PageObject {

    @FindBy(className = "clear-btn")
    WebElement CleanBton;

    @FindBy(xpath = "//input[@type=\"search\"]")
    WebElement cityInput;

    @FindBy(id = "zip")
    WebElement postalInput;

    @FindBy(id = "countryId")
    WebElement countryDropdown;

    @FindBy(css = "#countryId")
    WebElement countrySearchInput;

    @FindBy(xpath = "//span[contains(text(),'Next')]")
    WebElement nextDevicesBtn;

    public void ingresarCiudad(String ciudad) throws InterruptedException {
        Thread.sleep(2000);
        CleanBton.click();
        cityInput.sendKeys(ciudad);
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ngf-option .option")));
        element.click();
    }

    public void seleccionarPais(String pais) throws InterruptedException {
        Thread.sleep(2000);
        countryDropdown.click();
        countryDropdown.sendKeys(pais);
        countryDropdown.submit();

    }

    public void ingresarpostal (String zip) throws InterruptedException {
        Thread.sleep(2000);
        postalInput.click();
        postalInput.sendKeys(zip);
    }

    public void clicEnNextDevices() {
        nextDevicesBtn.click();
    }

    public void waitNextDevices() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(nextDevicesBtn));
    }

}
