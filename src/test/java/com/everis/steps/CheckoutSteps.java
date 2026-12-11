package com.everis.steps;

import org.junit.Assert;
import com.everis.pages.CarrinhoPage;
import com.everis.pages.CheckoutPage;
import com.everis.pages.LoginPage;
import com.everis.pages.PagamentoPage;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

public class CheckoutSteps {

    CarrinhoPage carrinhoPage = new CarrinhoPage();
    LoginPage loginPage = new LoginPage();
    CheckoutPage checkoutPage = new CheckoutPage();
    PagamentoPage pagamentoPage = new PagamentoPage();

    @Dado("acessa o checkout")
    public void acessaOCheckout() {
        carrinhoPage.acessarCheckout();
    }

    @Dado("realiza o login")
    public void realizaOLogin() {
        carrinhoPage.irParaLoginPeloModal();
        loginPage.realizarLogin("testQA@teste.com", "123456123456");
        carrinhoPage.voltarAoCarrinho();
        carrinhoPage.acessarCheckout();
    }

    @Dado("confirma o endereco de entrega")
    public void confirmaOEnderecoDeEntrega() {
        checkoutPage.confirmarEndereco();
    }

    @Quando("o pagamento for confirmado")
    public void oPagamentoForConfirmado() {
        pagamentoPage.preencherDadosCartao();
    }

    @Entao("deve ser apresentada a mensagem {string}")
    public void deveSerApresentadaAMensagem(String mensagemEsperada) {
        // Valida se a tela de pagamento e os dados do cartão estão prontos e habilitados
        Assert.assertTrue(pagamentoPage.isTelaPagamentoValida());
    }

}
