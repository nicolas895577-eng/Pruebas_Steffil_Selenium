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

public class Ejercicio18{

    static FileWriter logWriter;
    static WebDriver driver;
    static WebDriverWait wait;

    public static void main(String[] args) throws Exception {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio18");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio18/log.txt", true);

        try {

            driver.get("https://es.wikipedia.org/wiki/Wikipedia:Portada");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
            registrarVisita("Portada", "Evidencia/Ejercicio18/01_portada.png",
                    By.id("firstHeading"), "Evidencia/Ejercicio18/01b_titulo_portada.png");


            driver.get("https://es.wikipedia.org/wiki/Java_(lenguaje_de_programaci%C3%B3n)");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
            registrarVisita("Artículo Java", "Evidencia/Ejercicio18/02_java.png",
                    By.id("firstHeading"), "Evidencia/Ejercicio18/02b_titulo_java.png");


            driver.get("https://es.wikipedia.org/wiki/Selenium_(software)");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
            registrarVisita("Artículo Selenium", "Evidencia/Ejercicio18/03_selenium.png",
                    By.id("firstHeading"), "Evidencia/Ejercicio18/03b_titulo_selenium.png");


            driver.get("https://es.wikipedia.org/wiki/Portal:Actualidad");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
            registrarVisita("Portal Actualidad", "Evidencia/Ejercicio18/04_actualidad.png",
                    By.id("firstHeading"), "Evidencia/Ejercicio18/04b_titulo_actualidad.png");


            driver.get("https://es.wikipedia.org/wiki/Ayuda:Contenidos");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
            registrarVisita("Ayuda Contenidos", "Evidencia/Ejercicio18/05_ayuda.png",
                    By.id("firstHeading"), "Evidencia/Ejercicio18/05b_titulo_ayuda.png");

            log("Navegación completa finalizada: 5 secciones visitadas");

        } catch (Exception e) {
            log("ERROR: " + e.getMessage());
        } finally {
            logWriter.close();
            driver.quit();
        }
    }

    static void registrarVisita(String seccion, String rutaPantalla,
                                By elemento, String rutaElemento) throws Exception {
        Thread.sleep(1000);
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        log("Sección visitada: '" + seccion + "' | URL: " + driver.getCurrentUrl() + " | Hora: " + hora);
        capturarPantalla(driver, rutaPantalla);
        WebElement elem = driver.findElement(elemento);
        capturarElemento(elem, rutaElemento);
        log("Elemento importante capturado en sección '" + seccion + "': " + elem.getText());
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