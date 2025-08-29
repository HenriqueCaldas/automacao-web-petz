package br.com.petz.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import br.com.petz.utils.Screenshot;

public class SacolaPage {
	private WebDriver driver;
	private By valorProdutoCarrinho = By.cssSelector("div[data-testid='ptz-bag-resume-amount']");

	// construtor que recebe o driver
	public SacolaPage(WebDriver driver) {
		this.driver = driver;
	}

//	public String capturarValorProdutoCarrinho() {
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//	    // Aguarda até que o texto do elemento via JS não esteja vazio
//	    WebElement valorTotal = wait.until(driver -> {
//	        WebElement el = driver.findElement(valorProdutoCarrinho);
//	        String texto = (String) ((JavascriptExecutor) driver)
//	            .executeScript("return arguments[0].textContent.trim();", el);
//	        return !texto.isEmpty() ? el : null;
//	    });
//
//	    // Captura o texto via JS para garantir consistência
//	    String valor = (String) ((JavascriptExecutor) driver)
//	        .executeScript("return arguments[0].textContent.trim();", valorTotal);
//
//	    return valor; // Ex: "R$ 289,99"
//	}

	public String capturarValorProdutoCarrinho() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement valorTotal = wait.until(expectedConditions -> driver.findElement(valorProdutoCarrinho));
		String valor = (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].textContent.trim();",
				valorTotal);

		Screenshot.capturarComMarcacao(driver, valorTotal, "ValidaPrecoProduto");

		return valor;

	}
}
