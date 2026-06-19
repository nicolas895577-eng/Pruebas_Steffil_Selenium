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

public class Ejercicio5{

    static FileWriter logWriter;
    static WebDriverWait wait;
    static WebDriver driver;

    public static void main(String[] args) throws Exception {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio5");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio5/log.txt", true);

        try {

            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));
            log("Inicio: Demoblaze cargado");


            agregarProducto("Samsung galaxy s6", "Evidencia/Ejercicio5/01_producto1.png",
                    "Evidencia/Ejercicio5/02_nombre_producto1.png");


            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));


            agregarProducto("Nokia lumia 1520", "Evidencia/Ejercicio5/03_producto2.png",
                    "Evidencia/Ejercicio5/04_nombre_producto2.png");


            wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("totalp")));
            Thread.sleep(2000);
            capturarPantalla(driver, "Evidencia/Ejercicio5/05_carrito_dos_productos.png");
            log("Carrito con ambos productos capturado");


            WebElement total = driver.findElement(By.id("totalp"));
            capturarElemento(total, "Evidencia/Ejercicio5/06_total_carrito.png");
            log("Total del carrito: " + total.getText());

        } catch (Exception e) {
            log("ERROR: " + e.getMessage());
        } finally {
            logWriter.close();
            driver.quit();
        }
    }

    static void agregarProducto(String nombre, String rutaProducto, String rutaNombre) throws Exception {
        WebElement enlace = wait.until(ExpectedConditions.elementToBeClickable(By.linkText(nombre)));
        enlace.click();

        WebElement nombreProd = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".name")));
        Thread.sleep(1000);
        capturarPantalla(driver, rutaProducto);


        capturarElemento(nombreProd, rutaNombre);
        log("Producto agregado: " + nombreProd.getText());


        WebElement btnAdd = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a.btn-success")));
        btnAdd.click();
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alerta = driver.switchTo().alert();
        log("Alerta confirmación: " + alerta.getText());
        alerta.accept();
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