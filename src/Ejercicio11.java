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

public class Ejercicio11{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio11");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio11/log.txt", true);

        try {

            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));
            log("Inicio: Demoblaze cargado");
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio11/01_pagina_inicial.png");


            WebElement btnCart = wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur")));
            capturarElemento(btnCart, "Evidencia/Ejercicio11/02_boton_cart.png");
            log("Capturado botón Cart individual");


            btnCart.click();
            log("Ingreso al carrito sin agregar productos");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
            Thread.sleep(2000);
            capturarPantalla(driver, "Evidencia/Ejercicio11/03_ingreso_carrito.png");


            WebElement tablaCarrito = driver.findElement(By.cssSelector(".table-responsive, #tbodyid"));
            capturarElemento(tablaCarrito, "Evidencia/Ejercicio11/04_tabla_carrito.png");
            log("Capturada tabla del carrito individual");


            List<WebElement> filas = driver.findElements(By.cssSelector("#tbodyid tr"));
            if (filas.isEmpty()) {
                log("No se encontraron productos agregados. El carrito está vacío.");
            } else {
                log("El carrito contiene " + filas.size() + " fila(s) (esperado: 0)");
            }
            capturarPantalla(driver, "Evidencia/Ejercicio11/05_carrito_vacio.png");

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