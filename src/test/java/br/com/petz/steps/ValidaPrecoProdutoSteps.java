package br.com.petz.steps;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import br.com.petz.pages.BuscaPage;
import br.com.petz.pages.HomePage;
import br.com.petz.pages.PDPPage;
import br.com.petz.pages.SacolaPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ValidaPrecoProdutoSteps {
	
	String valorTotalSacola;
	String valorProdutoPDP;
	String valorProdutoBusca;
	

	WebDriver driver = Hooks.getDriver();
	HomePage home = new HomePage(driver);
	BuscaPage busca = new BuscaPage(driver);
	PDPPage pdp = new PDPPage(driver);
	SacolaPage sacola = new SacolaPage(driver);

	@Given("um usuário acessa a página inicial")
	public void um_usuário_acessa_a_página_inicial() {
		// Write code here that turns the phrase above into concrete actions
		home.aceitarCookies();
	}

	@When("busca por um produto específico")
	public void busca_por_um_produto_específico() {
		home.realizarBuscaDeProduto("Escada Baw & Miaw Grafite para Cães e Gatos");
		valorProdutoBusca = busca.capturarValorProduto();

	}

	@When("acessa a página de detalhes do produto \\(PDP)")
	public void acessa_a_página_de_detalhes_do_produto_pdp() {
		// Write code here that turns the phrase above into concrete actions
	    busca.acessaPDP();
	    valorProdutoPDP = pdp.capturarValorProduto();
	}

	@When("adiciona o produto ao carrinho")
	public void adiciona_o_produto_ao_carrinho() {
		// Write code here that turns the phrase above into concrete actions
		pdp.adicionarProdutoSacola();
		valorTotalSacola = sacola.capturarValorProdutoCarrinho();
	}

	@Then("o preço do produto deve ser consistente entre a página de resultado da busca, PDP e sacola")
	public void o_preço_do_produto_deve_ser_consistente_entre_a_página_de_resultado_da_busca_pdp_e_sacola() {
		// Write code here that turns the phrase above into concrete actions
		// Implement assertions to validate price consistency
		Assert.assertEquals("Valor da busca diferente do valor da PDP", valorProdutoBusca, valorProdutoPDP);
		Assert.assertEquals("Valor da PDP diferente do valor da sacola", valorProdutoPDP, valorTotalSacola);
	}
}
