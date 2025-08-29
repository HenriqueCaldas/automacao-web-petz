package br.com.petz.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import br.com.petz.utils.Screenshot;

public class PDPPage {
	private WebDriver driver;

	// Locators
	private By valorProduto = By.cssSelector(".current-price-left");
	private By btnAddSacola = By.cssSelector("#addToBag");

	// Constructor
	public PDPPage(WebDriver driver) {
		this.driver = driver;
	}

	// Actions
	public String capturarValorProduto() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement valor = wait.until(ExpectedConditions.visibilityOfElementLocated(valorProduto));
		Screenshot.capturarComMarcacao(driver, valor, "ValidaPrecoProduto");

		return valor.getText();
	}
	
	public void adicionarProdutoSacola() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement botaoAdicionar = wait.until(ExpectedConditions.presenceOfElementLocated(btnAddSacola));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", botaoAdicionar);
		 wait.until(ExpectedConditions.elementToBeClickable(botaoAdicionar)).click();
		//botaoAdicionar.click();
	}
}
