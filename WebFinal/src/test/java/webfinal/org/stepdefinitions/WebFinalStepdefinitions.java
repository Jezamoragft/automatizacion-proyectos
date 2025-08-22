package webfinal.org.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import webfinal.org.page.*;

import java.time.Duration;

public class WebFinalStepdefinitions {
    @Managed
    WebDriver driver;

    public Homepage homepage;
    public Personalpage personalpage;
    public AddressPage addressPage;
    public Devicespage devicespage;
    public Completepage completepage;

    @Given("Ingreso a la pagina utest")
    public void ingresoALaPaginaUtest() {
    homepage.openUrlPrueba("https://www.utest.com/");
    }
    @When("Completa el formulario")
    public void completaElFormulario() throws InterruptedException {
        // Homepage
    homepage.acceptCookies();
    homepage.JoinNow();

        // Personalpage
    personalpage.ingresarPrimerNombre("John");
    personalpage.ingresarApellido("Zamora");
    personalpage.seleccionarMesNacimiento("January");
    personalpage.seleccionarDiaNacimiento("16");
    personalpage.seleccionarAnioNacimiento("1990");
    personalpage.ingresarCorreo("JohnZamora@gft.com");
    personalpage.waitNextLocation();
    personalpage.clicEnNextLocation();

        // Addresspage
    addressPage.ingresarCiudad("Madrid, IA, USA");
    addressPage.waitNextDevices();
    addressPage.ingresarpostal("25300");
    addressPage.seleccionarPais("Colombia");
    addressPage.clicEnNextDevices();

        // Devicespage
    devicespage.clickUMobileDivice();
    devicespage.clickModel();
    devicespage.clicksystem();

        // Completepage
    completepage.Registrocontrasenas("Jezamoral123*");
    completepage.selectCheks();
    }

    @Then("Valido registro exitoso")
    public void validoRegistroExitoso() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/signup"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue("La URL no contiene /signup",
                currentUrl.contains("/signup"));
    }
}
