package br.com.petz.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	// Singleton instance of WebDriver
	private static WebDriver driver;

	public static WebDriver getDriver() {
	    if (driver == null) {
	        WebDriverManager.chromedriver().setup();

	        ChromeOptions options = new ChromeOptions();
	        options.setCapability(CapabilityType.PAGE_LOAD_STRATEGY, "none");

	        driver = new ChromeDriver(options);
	        driver.manage().window().maximize();       // Maximiza a janela
	        driver.manage().deleteAllCookies();        // Limpa os cookies
	    }
	    return driver;
	}


	// quit driver method
	public static void quitDriver() {
		if (driver != null) {
			driver.quit();
			driver = null; // Reset the driver instance
		}
	}
}
