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
import java.util.List;

public class Ejercicio8{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio8");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio8/log.txt", true);

        String categoria = "Phones";

        try {

            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));
            log("Inicio: Demoblaze cargado");
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio8/01_pagina_inicial.png");


            WebElement enlaceCategoria = wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText(categoria)));
            capturarElemento(enlaceCategoria, "Evidencia/Ejercicio8/02_enlace_categoria.png");
            log("Capturado enlace de categoría individual: " + categoria);


            enlaceCategoria.click();
            log("Categoría seleccionada: " + categoria);
            Thread.sleep(2000);


            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));
            capturarPantalla(driver, "Evidencia/Ejercicio8/03_categoria_seleccionada.png");


            List<WebElement> productos = driver.findElements(By.cssSelector("#tbodyid .card"));
            log("Cantidad de productos visibles en la categoría '" + categoria + "': " + productos.size());
            capturarPantalla(driver, "Evidencia/Ejercicio8/04_productos_mostrados.png");


            if (!productos.isEmpty()) {
                capturarElemento(productos.get(0), "Evidencia/Ejercicio8/05_tarjeta_producto.png");
                log("Capturada tarjeta de producto individual");
            } else {
                log("No se encontraron productos en la categoría");
            }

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