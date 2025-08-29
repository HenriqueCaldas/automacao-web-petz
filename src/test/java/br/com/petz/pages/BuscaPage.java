package br.com.petz.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import br.com.petz.utils.Screenshot;

public class BuscaPage {
	private WebDriver driver;
	private By produto = By.id("produto-href");
	private By valorProduto = By.cssSelector("p.ptz-card-price.ptz-card-price-showcase");
	
	//construtor
	public BuscaPage(WebDriver driver) {
		this.driver = driver;
	}
	
	//locators
	
	public String capturarValorProduto() {
	    // Espera o elemento do produto estar visível
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement elemento = wait.until(ExpectedConditions.visibilityOfElementLocated(produto));
	    // Faz scroll até o elemento
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elemento);
	    // Espera o valor do produto estar visível
	    WebElement valor = wait.until(ExpectedConditions.visibilityOfElementLocated(valorProduto));
	    Screenshot.capturarComMarcacao(driver, valor, "ValidaPrecoProduto");

	    return valor.getText().replace("\u00A0", " ").trim();
	}
	
	public void acessaPDP() {
		driver.findElement(valorProduto).click();
	}
}
