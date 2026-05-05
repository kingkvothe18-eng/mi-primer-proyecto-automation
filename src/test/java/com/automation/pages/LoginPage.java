package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By campoUsuario   = By.id("user-name");
    private By campoPassword  = By.id("password");
    private By botonLogin     = By.id("login-button");
    private By tituloPagina   = By.className("title");
    private By mensajeError   = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void abrirPagina() {
        driver.get("https://www.saucedemo.com");
    }

    public void ingresarUsuario(String usuario) {
        driver.findElement(campoUsuario).sendKeys(usuario);
    }

    public void ingresarPassword(String password) {
        driver.findElement(campoPassword).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(botonLogin).click();
    }

    public String obtenerTitulo() {
        return driver.findElement(tituloPagina).getText();
    }

    public String obtenerMensajeError() {
        return driver.findElement(mensajeError).getText();
    }
}