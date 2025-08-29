package br.com.petz.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    //private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By campoBusca = By.id("headerSearch");
    private By btnAceitarCookies = By.id("onetrust-accept-btn-handler");

    // Constructor
    public HomePage(WebDriver driver) {
        //this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void aceitarCookies() {
        waitUntilVisible(btnAceitarCookies).click();
    }

    public void realizarBuscaDeProduto(String produto) {
        WebElement campo = waitUntilVisible(campoBusca);
        campo.clear();
        campo.sendKeys(produto);
        campo.submit();
    }

    // Utility method
    private WebElement waitUntilVisible(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

	
}
