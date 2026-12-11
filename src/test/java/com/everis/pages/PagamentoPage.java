package com.everis.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.everis.util.Hooks;

public class PagamentoPage extends BasePage {

    @FindBy(xpath = "//h2[text()='Payment']")
    protected WebElement tituloPagamento;

    @FindBy(name = "name_on_card")
    protected WebElement nomeCartao;

    @FindBy(name = "card_number")
    protected WebElement numeroCartao;

    @FindBy(name = "cvc")
    protected WebElement cvc;

    @FindBy(name = "expiry_month")
    protected WebElement mesValidade;

    @FindBy(name = "expiry_year")
    protected WebElement anoValidade;

    @FindBy(id = "submit")
    protected WebElement botaoConfirmarPagamento;

    public PagamentoPage() {
        PageFactory.initElements(Hooks.getDriver(), this);
    }

    public void preencherDadosCartao() {
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), 10);
        wait.until(ExpectedConditions.visibilityOf(nomeCartao));

        nomeCartao.sendKeys("Teste QA");
        numeroCartao.sendKeys("4111111111111111");
        cvc.sendKeys("123");
        mesValidade.sendKeys("12");
        anoValidade.sendKeys("2030");
    }

    public boolean isTelaPagamentoValida() {
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), 10);
        wait.until(ExpectedConditions.visibilityOf(tituloPagamento));
        return tituloPagamento.isDisplayed() && botaoConfirmarPagamento.isEnabled();
    }
}
