package com.everis.steps;

import com.everis.pages.DetalheProdutoPage;
import com.everis.pages.ResultadoPesquisaPage;
import com.everis.util.Hooks;

import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Quando;

public class ResultadoPesquisaSteps {

	@Quando("^adiciona o produto \"(.*)\" ao carrinho$")
	public void adicionarProdutoAoCarrinho(String nomeProduto) {
		if (Hooks.getDriver().getCurrentUrl().contains("product_details")) {
			DetalheProdutoPage detalheProdutoPage = new DetalheProdutoPage();
			detalheProdutoPage.adicionarProdutoAoCarrinho();
		} else {
			ResultadoPesquisaPage resultadoPesquisaPage = new ResultadoPesquisaPage();
			resultadoPesquisaPage.adicionarProdutoAoCarrinho(nomeProduto);
		}
	}
	
	@E("^acessa o produto \"(.*)\"$")
	public void acessarProduto(String nomeProduto) {
		ResultadoPesquisaPage resultadoPesquisaPage = new ResultadoPesquisaPage();
		resultadoPesquisaPage.acessarProduto(nomeProduto);
	}
	
}
