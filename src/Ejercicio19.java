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

public class Ejercicio19{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio19");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio19/log.txt", true);

        try {

            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));
            log("Inicio: Demoblaze cargado");

            WebElement enlaceProducto = wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Samsung galaxy s6")));
            enlaceProducto.click();
            WebElement nombreProd = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".name")));
            Thread.sleep(1000);
            log("Producto seleccionado: " + nombreProd.getText());


            capturarElemento(nombreProd, "Evidencia/Ejercicio19/01_producto_seleccionado.png");


            capturarPantalla(driver, "Evidencia/Ejercicio19/02_antes_accion.png");
            log("Captura antes de la acción");


            WebElement btnAdd = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a.btn-success")));
            capturarElemento(btnAdd, "Evidencia/Ejercicio19/03_boton_alerta.png");
            log("Capturado botón Add to cart (genera la alerta)");


            btnAdd.click();
            capturarPantalla(driver, "Evidencia/Ejercicio19/04_despues_clic.png");
            log("Clic realizado en Add to cart");


            wait.until(ExpectedConditions.alertIsPresent());
            Alert alerta = driver.switchTo().alert();
            String textoAlerta = alerta.getText();
            log("Texto de la alerta capturado: " + textoAlerta);
            alerta.accept();

            
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio19/05_estado_posterior.png");
            log("Estado posterior a la alerta capturado");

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