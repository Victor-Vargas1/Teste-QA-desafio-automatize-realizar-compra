package com.everis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.everis.util.Hooks;

public class ResultadoPesquisaPage extends BasePage {

	@FindBy(xpath = "//div[@id='cartModal']//a[@href='/view_cart']")
	protected WebElement botaoVerCarrinhoModal;
	
	public ResultadoPesquisaPage() {
		PageFactory.initElements(Hooks.getDriver(), this);
	}

	public void adicionarProdutoAoCarrinho(String nomeProduto) {
		WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), 15);
		fecharAnuncioSeExistir();

		By xpathBotaoAdd = By.xpath(
			"//div[contains(@class,'productinfo')]//p[contains(.,'" + nomeProduto + "')]/following-sibling::a[contains(@class,'add-to-cart')]"
		);
		
		WebElement botaoAdd = wait.until(ExpectedConditions.presenceOfElementLocated(xpathBotaoAdd));
		
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", botaoAdd);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", botaoAdd);
		
		waitElement(botaoVerCarrinhoModal, 10).click();
		log("Adicionou o produto [" + nomeProduto + "] ao carrinho");
	}

	public void acessarProduto(String nomeProduto) {
		WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), 15);
		fecharAnuncioSeExistir();
		
		By xpathViewProduct = By.xpath(
			"//div[contains(@class,'productinfo')]//p[contains(.,'" + nomeProduto + "')]/ancestor::div[contains(@class,'product-image-wrapper')]//div[contains(@class,'choose')]//a"
		);
		
		WebElement botaoViewProduct = wait.until(ExpectedConditions.presenceOfElementLocated(xpathViewProduct));
		
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", botaoViewProduct);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", botaoViewProduct);
		
		if (driver.getCurrentUrl().contains("google_vignette")) {
			String urlProduto = botaoViewProduct.getAttribute("href");
			driver.navigate().to(urlProduto);
		}
		
		log("Acessou o produto: " + nomeProduto);
	}

	private void fecharAnuncioSeExistir() {
		if (driver.getCurrentUrl().contains("google_vignette")) {
			driver.navigate().refresh();
		}
	}

}

