package com.everis.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.everis.util.Hooks;

public class DetalheProdutoPage extends BasePage {

	@FindBy(css = "button.cart")
	protected WebElement botaoAdicionarAoCarrinho;
	
	@FindBy(id = "quantity")
	protected WebElement campoQuantidade;

	@FindBy(xpath = "//div[@id='cartModal']//a[@href='/view_cart']")
	protected WebElement botaoVerCarrinhoModal;

	public DetalheProdutoPage() {
		PageFactory.initElements(Hooks.getDriver(), this);
	}

	public void aumentarQuantidadeProduto() {
		waitElement(campoQuantidade, 10);
		campoQuantidade.sendKeys(Keys.ARROW_UP);
		log("Aumentou a quantidade do produto");
	}

	public void adicionarProdutoAoCarrinho() {
		botaoAdicionarAoCarrinho.click();
		waitElement(botaoVerCarrinhoModal, 10).click();
		log("Adicionou o produto ao carrinho pela tela de detalhes");
	}

}
