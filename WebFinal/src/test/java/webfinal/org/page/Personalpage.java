package webfinal.org.page;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Personalpage extends PageObject {

    @FindBy(id = "firstName")
    WebElement firstName;

    @FindBy(id = "lastName")
    WebElement lastName;

    @FindBy(id = "email")
    WebElement email;

    @FindBy(id = "birthMonth")
    WebElement birthMonth;

    @FindBy(id = "birthDay")
    WebElement birthDay;

    @FindBy(id = "birthYear")
    WebElement birthYear;

    @FindBy(css = "span[aria-label='Select a language']")
    WebElement language;

    @FindBy(xpath = "//span[contains(text(),'Next: Location')]")
    WebElement nextLocationButton;


    public void ingresarPrimerNombre(String nombre) {
        getDriver().manage().window().fullscreen();
        firstName.sendKeys(nombre);
    }

    public void ingresarApellido(String apellido) {
        lastName.sendKeys(apellido);
    }

    public void ingresarCorreo(String correo) {
        email.sendKeys(correo);
    }

    public void seleccionarMesNacimiento(String mes) {
        birthMonth.sendKeys(mes);
    }

    public void seleccionarDiaNacimiento(String dia) {
        birthDay.sendKeys(dia);
    }

    public void seleccionarAnioNacimiento(String ano) {
        birthYear.sendKeys(ano);
    }

    public void seleccionarIdioma(String idioma) {
        language.sendKeys(idioma);
        language.submit();
    }

    public void waitNextLocation() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(nextLocationButton));
        nextLocationButton.click();
    }

    public void clicEnNextLocation() {
        Actions actions = new Actions(getDriver());
        actions.doubleClick(nextLocationButton).perform();
    }


}
