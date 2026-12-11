package com.everis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.everis.util.Hooks;

public class CarrinhoPage extends BasePage {

	@FindBy(xpath = "//a[text()='Proceed To Checkout']")
	protected WebElement botaoCheckout;

	@FindBy(xpath = "//div[@id='checkoutModal']//u[text()='Register / Login']")
	protected WebElement linkLoginModal;

	public CarrinhoPage() {
		PageFactory.initElements(Hooks.getDriver(), this);
	}
	
	public boolean apresentouProdutoEsperadoNoCarrinho(String nomeProduto) {
		boolean apresentouProdutoEsperadoNoCarrinho = isElementDisplayed(
			By.xpath("//table[@id='cart_info_table']//tbody//a[text()='" + nomeProduto + "']")
		);
		
		if (apresentouProdutoEsperadoNoCarrinho) {
			log("Apresentou o produto [" + nomeProduto + "] no carrinho conforme esperado.");
			return true;
		}
		
		logFail("Deveria ter apresentado o produto [" + nomeProduto + "] no carrinho.");
		return false;
	}

	public boolean oProdutoApresentouQuantidadeEsperada(String nomeProduto, String quantidadeProdutoEsperada) {
		WebElement quantidadeProduto = driver.findElement(By.xpath(
			"//table[@id='cart_info_table']//a[text()='" + nomeProduto + "']/ancestor::tr//td[@class='cart_quantity']/button"
		));
		
		String quantidadeAtual = quantidadeProduto.getText().trim();
		boolean oProdutoApresentouQuantidadeEsperada = quantidadeProdutoEsperada.equals(quantidadeAtual);
		
		if (oProdutoApresentouQuantidadeEsperada) {
			log("Apresentou a quantidade [" + quantidadeAtual + "] do produto conforme esperado.");
			return true;
		}
		
		logFail("Não apresentou a quantidade de produto conforme esperado. Esperado: " + quantidadeProdutoEsperada + " | Atual: " + quantidadeAtual);
		return false;
	}

	public void acessarCheckout() {
		WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), 10);
		wait.until(ExpectedConditions.elementToBeClickable(botaoCheckout)).click();
	}

	public void irParaLoginPeloModal() {
		WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), 10);
		wait.until(ExpectedConditions.elementToBeClickable(linkLoginModal)).click();
	}

	public void voltarAoCarrinho() {
		Hooks.getDriver().get("https://automationexercise.com/view_cart");
	}
}
