package br.com.petz.steps;

import org.openqa.selenium.WebDriver;

import br.com.petz.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	private static WebDriver driver;

	@Before
	public void iniciar() {
		driver = DriverFactory.getDriver();
		driver.get("https://petz.com.br");
//		driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://petz.com.br");
	}

	@After
	public void finalizar() {
		DriverFactory.quitDriver();
		//driver.quit();
	}

	public static WebDriver getDriver() {
		return driver;
	}

}
