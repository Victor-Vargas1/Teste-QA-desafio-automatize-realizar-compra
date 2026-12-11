package com.everis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.everis.util.Hooks;

public class LoginPage extends BasePage {

    @FindBy(xpath = "//input[@data-qa='login-email']")
    protected WebElement campoEmail;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    protected WebElement campoSenha;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    protected WebElement botaoLogin;

    public LoginPage() {
        PageFactory.initElements(Hooks.getDriver(), this);
    }

    public void realizarLogin(String email, String senha) {
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), 10);

        // Espera o campo de e-mail ficar visível na tela antes de digitar
        wait.until(ExpectedConditions.visibilityOf(campoEmail));
        campoEmail.sendKeys(email);
        campoSenha.sendKeys(senha);

        // Espera o botão de login aparecer e clica usando JavaScript (evita bloqueios de banner)
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@data-qa='login-button']")));
        ((JavascriptExecutor) Hooks.getDriver()).executeScript("arguments[0].click();", btn);
    }
}
