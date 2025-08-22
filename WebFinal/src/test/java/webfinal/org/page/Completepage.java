package webfinal.org.page;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Completepage extends PageObject {

    //Elementos ultima pantalla del registro

    @FindBy(id = "password")
    WebElement clickPass;
//By clickPass = By.xpath("//*[@id=\"password\"]");

    @FindBy(id = "confirmPassword")
    WebElement clickConfirmPass;
//By clickConfirmPass = By.xpath("//*[@id=\"confirmPassword\"]");

    By clickStay = By.xpath("//*[@id=\"regs_container\"]/div/div[2]/div/div[2]/div/form/div[4]/label/span");
    By clickIHaveReadOne = By.xpath("//*[@id=\"regs_container\"]/div/div[2]/div/div[2]/div/form/div[5]/label/span[1]");


    By clickIHaveReadTwo = By.xpath("//*[@id=\"regs_container\"]/div/div[2]/div/div[2]/div/form/div[6]/label/span[1]");
    By clickCompleteSetup = By.xpath("//*[@id=\"laddaBtn\"]");

    public void Registrocontrasenas (String contrasena) {

        try {
            // Espera
            WebDriverWait waitBoton = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement campo = waitBoton.until(ExpectedConditions.elementToBeClickable(clickPass));
            Thread.sleep(2000);
            campo.sendKeys(contrasena);
            System.out.println("nueva contraseña");

        } catch (TimeoutException e) {
            System.out.println("Tiempo agotado: no se logro ingresar la nueva contraseña");
            return;
        } catch (NoSuchElementException e) {
            System.out.println("el campo para ingresar nueva contraseña no estuvo listo");
            return;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        try {
            WebDriverWait waitBoton = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            WebElement campo = waitBoton.until(ExpectedConditions.elementToBeClickable(clickConfirmPass));
            Thread.sleep(2000);
            campo.sendKeys(contrasena);
            System.out.println("confirmación nueva contraseña");

        } catch (TimeoutException e) {
            System.out.println("Tiempo agotado: no se logro ingresar la confirmación nueva contraseña");
            return;
        } catch (NoSuchElementException e) {
            System.out.println("el campo para ingresar confirmación nueva contraseña no estuvo listo");
            return;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public void selectCheks () {
        WebDriverWait waitBoton = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        WebElement checkBoxStay = waitBoton.until(ExpectedConditions.elementToBeClickable(clickStay));
        checkBoxStay.click();

        WebElement checkBoxOne = waitBoton.until(ExpectedConditions.elementToBeClickable(clickIHaveReadOne));
        checkBoxOne.click();

        WebElement checkBoxTwo = waitBoton.until(ExpectedConditions.elementToBeClickable(clickIHaveReadTwo));
        checkBoxTwo.click();

        WebElement CompleteSetup = waitBoton.until(ExpectedConditions.elementToBeClickable(clickCompleteSetup));
        CompleteSetup.click();
    }
}
