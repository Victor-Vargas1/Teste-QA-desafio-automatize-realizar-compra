package com.everis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.everis.util.Hooks;

public class HomePage extends BasePage {

	public HomePage() {
		PageFactory.initElements(Hooks.getDriver(), this);
	}

	public void pesquisarProduto(String nomeProduto) {
		WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), 15);
		
		if (!Hooks.getDriver().getCurrentUrl().contains("/products")) {
			Hooks.getDriver().navigate().to("https://automationexercise.com/products");
		}
		
		if (Hooks.getDriver().getCurrentUrl().contains("google_vignette")) {
			Hooks.getDriver().navigate().to("https://automationexercise.com/products");
		}
		
		WebElement campoBusca = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
		campoBusca.clear();
		campoBusca.sendKeys(nomeProduto);
		
		WebElement botaoLupa = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("submit_search")));
		((JavascriptExecutor) Hooks.getDriver()).executeScript("arguments[0].click();", botaoLupa);
		
		log("Pesquisou pelo produto: " + nomeProduto);
	}

}
