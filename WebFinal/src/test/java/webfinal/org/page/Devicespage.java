package webfinal.org.page;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Devicespage extends PageObject {

    By clickUMobileDivice = By.xpath("//*[@id=\"mobile-device\"]/div[1]/div[2]/div/div[1]/span/span[1]");
    By clickSelectDivice = By.xpath("//*[@id=\"ui-select-choices-row-3-2\"]/span/div");


    By clickModel = By.xpath("//*[@id=\"mobile-device\"]/div[2]/div[2]/div/div[1]/span/span[1]");
    By clickSelectModel = By.xpath("//*[@id=\"ui-select-choices-row-4-72\"]/span/div");

    By clicksystem = By.xpath("//*[@id=\"mobile-device\"]/div[3]/div[2]/div/div[1]/span");
    By clickSelectSystem = By.xpath("//*[@id=\"ui-select-choices-row-5-0\"]/span/div");

    By clickLastStep = By.xpath("//*[@id=\"regs_container\"]/div/div[2]/div/div[2]/div/div[2]/div/button");

    public void clickUMobileDivice() {
        try {
            // Espera y clic para abrir la lista
            WebDriverWait waitBoton = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement boton = waitBoton.until(ExpectedConditions.elementToBeClickable(clickUMobileDivice));
            Thread.sleep(1000);
            boton.click();

        } catch (TimeoutException e) {

            return;
        } catch (NoSuchElementException e) {

            return;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        try {
            // Espera y clic para seleccionar Windows
            WebDriverWait waitDivice = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement opcionDivice = waitDivice.until(ExpectedConditions.elementToBeClickable(clickSelectDivice));
            Thread.sleep(1000);
            opcionDivice.click();
        }
        catch (TimeoutException | InterruptedException e) {}

    }

    public void clickModel() {
        try {
            // Espera y clic para abrir la lista
            WebDriverWait waitBoton = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement boton = waitBoton.until(ExpectedConditions.elementToBeClickable(clickModel));
            Thread.sleep(1000);
            boton.click();

        } catch (TimeoutException e) {

            return;
        } catch (NoSuchElementException e) {
            System.out.println("El botón 'Modelo' no existe en la página.");
            return;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        try {
            // Espera y clic para seleccionar Windows
            WebDriverWait waitModel = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement opcionModel = waitModel.until(ExpectedConditions.elementToBeClickable(clickSelectModel));
            Thread.sleep(1000);
            opcionModel.click();
            System.out.println("'iPhone 12 Pro Max' seleccionado correctamente.");
        } catch (TimeoutException | InterruptedException e) {
            System.out.println("Tiempo agotado: La opción 'iPhone 12 Pro Max' no estuvo disponible.");
        }

    }

    public void clicksystem() {
        try {
            // Espera y clic para abrir la lista
            WebDriverWait waitBoton = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement boton = waitBoton.until(ExpectedConditions.elementToBeClickable(clicksystem));
            Thread.sleep(1000);
            boton.click();

        } catch (TimeoutException e) {
            System.out.println("Tiempo agotado: El botón 'Sistema' no estuvo listo.");
            return;
        } catch (NoSuchElementException e) {
            System.out.println("El botón 'Sistema' no existe en la página.");
            return;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        try {
            // Espera y clic para seleccionar Windows
            WebDriverWait waitSystem = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement opcionSystem = waitSystem.until(ExpectedConditions.elementToBeClickable(clickSelectSystem));
            Thread.sleep(1000);
            opcionSystem.click();
        } catch (TimeoutException | InterruptedException e) {
            System.out.println("Tiempo agotado: La opción 'IOS 14' no estuvo disponible.");
        }
        try {
            // Espera y clic para seleccionar Windows
            WebDriverWait waitBotonLastStep = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement opcionBotonLastStep = waitBotonLastStep.until(ExpectedConditions.elementToBeClickable(clickLastStep));
            Thread.sleep(1000);
            opcionBotonLastStep.click();
            System.out.println("'Next: Last Step' seleccionado correctamente.");
        } catch (TimeoutException | InterruptedException e) {
            System.out.println("Tiempo agotado: La opción 'Next: Last Step' no estuvo disponible.");
        }

        // Espera para la URL
        WebDriverWait waitUrl = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        boolean enPaginaCorrecta = waitUrl.until(
                ExpectedConditions.urlToBe("https://www.utest.com/signup/complete")
        );

        if (enPaginaCorrecta) {
            System.out.println("Ya estás en la página de dirección.");
        } else {
            System.out.println("La URL no es la esperada después de hacer clic.");
        }
    }

}
