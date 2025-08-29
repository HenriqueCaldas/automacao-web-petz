package br.com.petz.tests;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.com.petz.pages.BuscaPage;
import br.com.petz.pages.HomePage;
import br.com.petz.pages.PDPPage;
import br.com.petz.pages.SacolaPage;
import br.com.petz.utils.DriverFactory;

public class ValidaPrecoProdutoTest {

	@Before
	public void setup() {
		// drive factory
		DriverFactory.getDriver().get("https://petz.com.br");
	}

	@Test
	public void deveValidarPrecoConsistenteEntreBuscaPDPESacola() {
		HomePage home = new HomePage(DriverFactory.getDriver());
		BuscaPage busca = new BuscaPage(DriverFactory.getDriver());
		PDPPage pdp = new PDPPage(DriverFactory.getDriver());
		SacolaPage sacola = new SacolaPage(DriverFactory.getDriver());
		
		home.aceitarCookies();
		home.realizarBuscaDeProduto("Escada Baw & Miaw Grafite para Cães e Gatos");
		
		String valorProdutoBusca = busca.capturarValorProduto();
		busca.acessaPDP();
		
		String valorProdutoPDP = pdp.capturarValorProduto();
		pdp.adicionarProdutoSacola();
		
		String valorTotalSacola = sacola.capturarValorProdutoCarrinho();
		//valorTotalSacola = "R$ 124.90";
		Assert.assertEquals("Valor da busca diferente do valor da PDP", valorProdutoBusca, valorProdutoPDP);
		Assert.assertEquals("Valor da PDP diferente do valor da sacola", valorProdutoPDP, valorTotalSacola);

	}
	
    @After
	 public void teardown() {
    	DriverFactory.getDriver().quit();
	 }
	

}
