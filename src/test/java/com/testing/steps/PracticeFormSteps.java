package com.testing.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Map;

public class PracticeFormSteps {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Given("que el usuario abre el formulario de registro")
    public void abrirFormulario() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    @When("completa los campos obligatorios:")
    public void completarCamposObligatorios(Map<String, String> data) {
        if (data.containsKey("firstName"))
            driver.findElement(By.id("firstName")).sendKeys(data.get("firstName"));

        if (data.containsKey("lastName"))
            driver.findElement(By.id("lastName")).sendKeys(data.get("lastName"));

        if (data.containsKey("gender"))
            seleccionarGenero(data.get("gender"));

        if (data.containsKey("mobile"))
            driver.findElement(By.id("userNumber")).sendKeys(data.get("mobile"));
    }

    @When("completa solo algunos campos:")
    @And("completa únicamente algunos campos:")
    public void completarAlgunosCampos(Map<String, String> data) {
        completarCamposObligatorios(data);
    }

    @And("completa los campos adicionales:")
    public void completarCamposAdicionales(Map<String, String> data) {
        if (data.containsKey("email"))
            driver.findElement(By.id("userEmail")).sendKeys(data.get("email"));

        if (data.containsKey("hobbies"))
            seleccionarHobby(data.get("hobbies"));

        if (data.containsKey("currentAddress"))
            driver.findElement(By.id("currentAddress")).sendKeys(data.get("currentAddress"));
    }

    private void seleccionarGenero(String gender) {
        String genderId = "gender-radio-1"; // default male

        if (gender.equalsIgnoreCase("female")) genderId = "gender-radio-2";
        if (gender.equalsIgnoreCase("other")) genderId = "gender-radio-3";

        WebElement label = driver.findElement(By.cssSelector("label[for='" + genderId + "']"));
        label.click();
    }

    private void seleccionarHobby(String hobby) {
        cerrarAnuncios();

        String hobbyId = "hobbies-checkbox-1";

        if (hobby.equalsIgnoreCase("reading")) hobbyId = "hobbies-checkbox-2";
        if (hobby.equalsIgnoreCase("music")) hobbyId = "hobbies-checkbox-3";

        WebElement label = driver.findElement(By.cssSelector("label[for='" + hobbyId + "']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", label);
    }

    @And("envía el formulario")
    public void enviarFormulario() {
        cerrarAnuncios();

        WebElement submit = driver.findElement(By.id("submit"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
    }

    @Then("debería visualizar un mensaje o modal de registro exitoso")
    public void validarModalVisible() {
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("example-modal-sizes-title-lg")
        ));
        Assertions.assertTrue(modal.isDisplayed(), "El modal no se mostró correctamente");
    }

    @Then("el título del modal debería ser {string}")
    public void validarTituloModal(String tituloEsperado) {
        WebElement modalTitle = driver.findElement(By.id("example-modal-sizes-title-lg"));
        Assertions.assertEquals(tituloEsperado, modalTitle.getText());
    }

    @Then("el contenido del modal debería mostrar el nombre completo {string}")
    public void validarContenidoModal(String nombreCompleto) {
        WebElement table = driver.findElement(By.cssSelector(".table-responsive"));
        Assertions.assertTrue(
                table.getText().contains(nombreCompleto),
                "El modal no contiene el nombre esperado"
        );
    }

    @When("intenta enviar el formulario sin llenar los campos obligatorios")
    public void intenta_enviar_el_formulario_sin_llenar_los_campos_obligatorios() {
        cerrarAnuncios();

        WebElement submit = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
    }

    @Then("el formulario no debe enviarse correctamente")
    public void el_formulario_no_debe_enviarse_correctamente() {
        boolean modalVisible = !driver.findElements(By.id("example-modal-sizes-title-lg")).isEmpty();
        Assertions.assertFalse(modalVisible, "El formulario NO debería haberse enviado");
    }

    @After
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }

    private void cerrarAnuncios() {
        try {
            for (WebElement iframe : driver.findElements(By.tagName("iframe"))) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].remove();", iframe);
            }
        } catch (Exception ignored) {}
    }
}
