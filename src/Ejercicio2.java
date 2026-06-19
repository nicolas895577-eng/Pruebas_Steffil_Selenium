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

public class Ejercicio2{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio2");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio2/log.txt", true);

        String terminoBusqueda = "dress";

        try {

            driver.get("https://automationexercise.com/");
            log("Inicio: Automation Exercise cargado");


            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href='/products']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            capturarPantalla(driver, "Evidencia/Ejercicio2/01_pagina_productos.png");
            log("Sección Products abierta y capturada");


            WebElement campoBusqueda = driver.findElement(By.id("search_product"));
            capturarElemento(campoBusqueda, "Evidencia/Ejercicio2/02_campo_busqueda.png");
            log("Capturado campo de búsqueda individual");


            WebElement btnBuscar = driver.findElement(By.id("submit_search"));
            capturarElemento(btnBuscar, "Evidencia/Ejercicio2/03_boton_buscar.png");
            log("Capturado botón buscar individual");


            campoBusqueda.sendKeys(terminoBusqueda);
            log("Búsqueda realizada: '" + terminoBusqueda + "'");
            btnBuscar.click();


            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".features_items")));
            Thread.sleep(1500);
            capturarPantalla(driver, "Evidencia/Ejercicio2/04_resultado_busqueda.png");

            List<WebElement> resultados = driver.findElements(By.cssSelector(".features_items .product-image-wrapper"));
            if (!resultados.isEmpty()) {
                log("Resultados encontrados: " + resultados.size() + " producto(s)");

                // Captura individual de una tarjeta de producto
                WebElement tarjeta = resultados.get(0);
                capturarElemento(tarjeta, "Evidencia/Ejercicio2/05_tarjeta_producto.png");
                log("Capturada tarjeta de producto encontrado");
            } else {
                log("No se encontraron resultados para '" + terminoBusqueda + "'");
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