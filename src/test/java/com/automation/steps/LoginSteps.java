package com.automation.steps;

import com.automation.pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
    }

    @Given("el usuario está en la página de login")
    public void elUsuarioEstaEnLaPaginaDeLogin() {
        loginPage.abrirPagina();
    }

    @When("ingresa el usuario {string} y password {string}")
    public void ingresaCredenciales(String usuario, String password) {
        loginPage.ingresarUsuario(usuario);
        loginPage.ingresarPassword(password);
        loginPage.clickLogin();
    }

    @Then("debe ver la página de productos")
    public void debeVerLaPaginaDeProductos() {
        Assert.assertEquals("Products", loginPage.obtenerTitulo());
    }

    @Then("debe ver el mensaje de error {string}")
    public void debeVerMensajeDeError(String mensajeEsperado) {
        Assert.assertEquals(mensajeEsperado, loginPage.obtenerMensajeError());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}