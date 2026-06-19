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

public class Ejercicio16{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio16");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio16/log.txt", true);

        String tema = "Software testing";

        try {

            driver.get("https://es.wikipedia.org/");
            WebElement barra = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input[name='search']")));
            log("Tema consultado: '" + tema + "'");
            barra.sendKeys(tema);
            Thread.sleep(800);
            capturarPantalla(driver, "Evidencia/Ejercicio16/01_busqueda.png");

            driver.findElement(By.cssSelector("button.cdx-search-input__end-button, button[type='submit']")).click();


            WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("firstHeading")));
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio16/02_resultado.png");
            log("URL del resultado: " + driver.getCurrentUrl());


            capturarElemento(titulo, "Evidencia/Ejercicio16/03_titulo.png");
            log("Título obtenido: " + titulo.getText());
            capturarPantalla(driver, "Evidencia/Ejercicio16/04_encabezado_articulo.png");


            try {
                WebElement primerParrafo = driver.findElement(
                        By.cssSelector("#mw-content-text .mw-parser-output > p:not(.mw-empty-elt)"));
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block:'center'});", primerParrafo);
                Thread.sleep(500);
                capturarElemento(primerParrafo, "Evidencia/Ejercicio16/05_primer_parrafo.png");
                log("Capturado primer párrafo del artículo");
            } catch (Exception e) {
                log("No se pudo capturar el primer párrafo: " + e.getMessage());
            }


            try {
                WebElement infobox = driver.findElement(By.cssSelector("table.infobox"));
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block:'center'});", infobox);
                Thread.sleep(500);
                capturarElemento(infobox, "Evidencia/Ejercicio16/06_tabla_lateral.png");
                log("Capturada tabla lateral (infobox)");
            } catch (Exception e) {
                log("El artículo no tiene tabla lateral (infobox)");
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