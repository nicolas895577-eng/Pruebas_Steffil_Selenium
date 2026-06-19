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

public class Ejercicio9{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio9");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio9/log.txt", true);

        try {

            driver.get("https://automationexercise.com/");
            log("Inicio: Automation Exercise cargado");
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href='/products']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".features_items")));
            Thread.sleep(1500);
            capturarPantalla(driver, "Evidencia/Ejercicio9/01_pantalla_productos.png");
            log("Sección Products abierta y capturada");


            List<WebElement> productos = driver.findElements(
                    By.cssSelector(".features_items .product-image-wrapper"));
            log("Productos detectados: " + productos.size());

            if (productos.size() >= 3) {

                for (int i = 0; i < 3; i++) {

                    ((JavascriptExecutor) driver).executeScript(
                            "arguments[0].scrollIntoView({block:'center'});", productos.get(i));
                    Thread.sleep(500);
                    capturarElemento(productos.get(i),
                            "Evidencia/Ejercicio9/0" + (i + 2) + "_tarjeta_producto" + (i + 1) + ".png");
                    log("Capturada tarjeta de producto " + (i + 1));
                }


                WebElement primerProducto = productos.get(0);
                WebElement nombre = primerProducto.findElement(By.cssSelector(".productinfo p"));
                WebElement precio = primerProducto.findElement(By.cssSelector(".productinfo h2"));
                WebElement imagen = primerProducto.findElement(By.cssSelector(".productinfo img"));

                capturarElemento(nombre, "Evidencia/Ejercicio9/05_nombre_producto.png");
                capturarElemento(precio, "Evidencia/Ejercicio9/06_precio_producto.png");
                capturarElemento(imagen, "Evidencia/Ejercicio9/07_imagen_producto.png");
                log("Producto detallado -> Nombre: " + nombre.getText() + " | Precio: " + precio.getText());
            } else {
                log("No se detectaron suficientes productos (mínimo 3 requeridos)");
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