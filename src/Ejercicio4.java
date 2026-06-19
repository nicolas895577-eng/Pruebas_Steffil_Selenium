import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ejercicio4{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio4");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio4/log.txt", true);

        String palabraBuscada = "Selenium";

        try {

            driver.get("https://es.wikipedia.org/");
            log("Inicio: página principal de Wikipedia cargada. URL: " + driver.getCurrentUrl());
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input[name='search']")));
            capturarPantalla(driver, "Evidencia/Ejercicio4/01_pagina_principal.png");


            WebElement barraBusqueda = driver.findElement(By.cssSelector("input[name='search']"));
            capturarElemento(barraBusqueda, "Evidencia/Ejercicio4/02_barra_busqueda.png");
            log("Capturada barra de búsqueda individual");


            barraBusqueda.sendKeys(palabraBuscada);
            log("Palabra buscada: '" + palabraBuscada + "'");
            Thread.sleep(800);


            WebElement btnBuscar = driver.findElement(By.cssSelector("button.cdx-search-input__end-button, button[type='submit']"));
            capturarElemento(btnBuscar, "Evidencia/Ejercicio4/03_boton_busqueda.png");
            log("Capturado botón de búsqueda individual");

            btnBuscar.click();


            WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("firstHeading")));
            Thread.sleep(1000);
            log("URL cargada del resultado: " + driver.getCurrentUrl());
            capturarPantalla(driver, "Evidencia/Ejercicio4/04_resultado_busqueda.png");


            capturarElemento(titulo, "Evidencia/Ejercicio4/05_titulo_principal.png");
            log("Resultado encontrado. Título del artículo: " + titulo.getText());

        } catch (Exception e) {
            log("ERROR: " + e.getMessage());
        } finally {
            logWriter.close();
            driver.quit();
        }
    }

    static void log(String mensaje) throws Exception {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        logWriter.write("[" + fecha + "] " + mensaje + "\n");
        logWriter.flush();
        System.out.println("[" + fecha + "] " + mensaje);
    }

    static void capturarPantalla(WebDriver driver, String ruta) throws Exception {
        File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(origen, new File(ruta));
    }

    static void capturarElemento(WebElement elemento, String ruta) throws Exception {
        File origen = elemento.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(origen, new File(ruta));
    }
}