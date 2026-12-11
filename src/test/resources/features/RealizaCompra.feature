#language: pt
#encoding: utf-8

Funcionalidade: Realizar Compra no E-commerce

	Como um comprador
	Quero ver a lista de produtos disponiveis
	Para que eu possa escolher qual devo comprar
		
  		
  Cenario: Adicionar produto ao carrinho
  	Dado que um usuario acessa o site "https://automationexercise.com/products"
  	E pesquisa pelo produto "Blue Top"
  	Quando adiciona o produto "Blue Top" ao carrinho
  	Entao o produto "Blue Top" deve estar presente no carrinho

  
  Cenario: Aumentar a quantidade de produto atraves do detalhes do produto
  	Dado que um usuario acessa o site "https://automationexercise.com/products"
  	E pesquisa pelo produto "Dress"
  	E acessa o produto "Sleeveless Dress"
  	E aumenta a quantidade produto
  	Quando adiciona o produto "Sleeveless Dress" ao carrinho
  	Entao o produto "Sleeveless Dress" deve possuir a quantidade 2

  	@test
	Cenario: Realizar Compra
	  Dado que um usuario acessa o site "https://automationexercise.com/products"
	  E pesquisa pelo produto "Blue Top"
	  E adiciona o produto "Blue Top" ao carrinho
	  E acessa o checkout
	  E realiza o login
	  E confirma o endereco de entrega
	  Quando o pagamento for confirmado
	  Entao deve ser apresentada a mensagem "ORDER PLACED!"
