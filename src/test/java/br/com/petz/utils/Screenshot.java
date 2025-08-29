package br.com.petz.utils;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.imageio.ImageIO;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Screenshot {
	
	public static void capturarComMarcacao(WebDriver driver, WebElement elementoDestacado, String nomeTeste) {
		try {
			// Captura screenshot
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			BufferedImage imagem = ImageIO.read(src);

			// Pega posição e tamanho do elemento
			Point ponto = elementoDestacado.getLocation();
			Dimension tamanho = elementoDestacado.getSize();

			// Desenha retângulo vermelho
			Graphics2D g2d = imagem.createGraphics();
			g2d.setColor(Color.RED);
			g2d.setStroke(new BasicStroke(3));
			g2d.drawRect(ponto.getX(), ponto.getY(), tamanho.getWidth(), tamanho.getHeight());
			g2d.dispose();

			// Cria nome do arquivo com timestamp
			String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
			String caminho = "screenshots/" + nomeTeste + "_" + timestamp + ".png";

			// Salva imagem
			ImageIO.write(imagem, "png", new File(caminho));
			System.out.println("Screenshot salva em: " + caminho);
		} catch (IOException e) {
			System.out.println("Erro ao salvar screenshot: " + e.getMessage());
		}
	}

}
