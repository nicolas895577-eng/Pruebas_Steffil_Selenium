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

public class Ejercicio17{

    static FileWriter logWriter;
    static String carpetaBase = "Evidencia/Ejercicio17";

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File(carpetaBase);
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter(carpetaBase + "/log.txt", true);

        try {

            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));
            log("Etapa 1: Demoblaze cargado");
            capturarPantalla(driver, "etapa_inicio");


            WebElement tarjeta = driver.findElement(By.cssSelector(".card"));
            capturarElemento(tarjeta, "elem_tarjeta");

            // Etapa 2: categoría Phones
            WebElement phones = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Phones")));
            capturarElemento(phones, "elem_categoria_phones");
            phones.click();
            Thread.sleep(2000);
            log("Etapa 2: categoría Phones seleccionada");
            capturarPantalla(driver, "etapa_categoria");


            WebElement producto = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".card-title a")));
            String nombre = producto.getText();
            producto.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".name")));
            Thread.sleep(1000);
            log("Etapa 3: detalle del producto '" + nombre + "'");
            capturarPantalla(driver, "etapa_detalle");


            WebElement nombreProd = driver.findElement(By.cssSelector(".name"));
            capturarElemento(nombreProd, "elem_nombre_producto");
            WebElement btnAdd = driver.findElement(By.cssSelector("a.btn-success"));
            capturarElemento(btnAdd, "elem_boton_add");


            btnAdd.click();
            wait.until(ExpectedConditions.alertIsPresent());
            Alert a = driver.switchTo().alert();
            log("Etapa 4: producto agregado. Alerta: " + a.getText());
            a.accept();


            wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("totalp")));
            Thread.sleep(1500);
            log("Etapa 5: carrito mostrado");
            capturarPantalla(driver, "etapa_carrito");


            WebElement total = driver.findElement(By.id("totalp"));
            capturarElemento(total, "elem_total");

        } catch (Exception e) {
            log("ERROR: " + e.getMessage());
        } finally {
            logWriter.close();
            driver.quit();
        }
    }

    static String timestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS"));
    }

    static void log(String mensaje) throws Exception {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        logWriter.write("[" + fecha + "] " + mensaje + "\n");
        logWriter.flush();
        System.out.println("[" + fecha + "] " + mensaje);
    }

    static void capturarPantalla(WebDriver driver, String prefijo) throws Exception {
        String ruta = carpetaBase + "/" + prefijo + "_" + timestamp() + ".png";
        File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(origen, new File(ruta));
        log("Evidencia creada (pantalla): " + ruta);
    }

    static void capturarElemento(WebElement elemento, String prefijo) throws Exception {
        String ruta = carpetaBase + "/" + prefijo + "_" + timestamp() + ".png";
        File origen = elemento.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(origen, new File(ruta));
        log("Evidencia creada (elemento): " + ruta);
    }
}