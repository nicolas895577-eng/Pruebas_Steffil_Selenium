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

public class Ejercicio12{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio12");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio12/log.txt", true);

        try {

            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));
            log("Inicio: Demoblaze cargado");

            WebElement enlaceProducto = wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Samsung galaxy s6")));
            enlaceProducto.click();
            WebElement btnAdd = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a.btn-success")));
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio12/01_producto.png");
            btnAdd.click();
            wait.until(ExpectedConditions.alertIsPresent());
            Alert a = driver.switchTo().alert();
            log("Producto agregado al carrito. Alerta: " + a.getText());
            a.accept();


            wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("totalp")));
            Thread.sleep(1500);
            capturarPantalla(driver, "Evidencia/Ejercicio12/02_carrito.png");
            log("Carrito capturado");


            WebElement btnPlaceOrder = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button[data-target='#orderModal']")));
            capturarElemento(btnPlaceOrder, "Evidencia/Ejercicio12/03_boton_placeorder.png");
            log("Capturado botón Place Order individual");
            btnPlaceOrder.click();


            WebElement formulario = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("orderModal")));
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio12/04_formulario_compra.png");
            capturarElemento(formulario, "Evidencia/Ejercicio12/05_formulario_individual.png");
            log("Formulario de compra abierto (campos vacíos)");


            driver.findElement(By.cssSelector("#orderModal .btn-primary")).click();
            log("Intento de compra con datos incompletos");


            WebElement alerta = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".sweet-alert, .alert")));
            Thread.sleep(500);
            capturarPantalla(driver, "Evidencia/Ejercicio12/06_alerta.png");
            capturarElemento(alerta, "Evidencia/Ejercicio12/07_alerta_individual.png");
            log("Intento fallido de compra. Alerta mostrada: " + alerta.getText());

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