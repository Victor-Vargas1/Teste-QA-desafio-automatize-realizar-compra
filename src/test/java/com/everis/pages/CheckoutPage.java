package com.everis.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.everis.util.Hooks;

public class CheckoutPage extends BasePage {

    @FindBy(xpath = "//a[text()='Place Order']")
    protected WebElement botaoPlaceOrder;

    public CheckoutPage() {
        PageFactory.initElements(Hooks.getDriver(), this);
    }

    public void confirmarEndereco() {
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), 10);
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.xpath("//a[text()='Place Order']")));
        
        // Rola até o botão e clica via JavaScript para não ser bloqueado por anúncios
        JavascriptExecutor js = (JavascriptExecutor) Hooks.getDriver();
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", botaoPlaceOrder);
        js.executeScript("arguments[0].click();", botaoPlaceOrder);
    }
}
