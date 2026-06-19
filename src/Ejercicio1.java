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

public class Ejercicio1{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio1");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio1/log.txt", true);

        try {

            driver.get("https://www.demoblaze.com/");
            log("Inicio: página principal de Demoblaze cargada");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));
            capturarPantalla(driver, "Evidencia/Ejercicio1/01_pagina_inicial.png");


            WebElement tarjeta = driver.findElement(By.cssSelector(".card"));
            capturarElemento(tarjeta, "Evidencia/Ejercicio1/02_tarjeta_producto.png");
            log("Capturada tarjeta de producto individual");


            WebElement enlaceProducto = wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Samsung galaxy s6")));
            String nombreProducto = enlaceProducto.getText();
            enlaceProducto.click();
            log("Producto seleccionado: " + nombreProducto);


            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".name")));
            capturarPantalla(driver, "Evidencia/Ejercicio1/03_detalle_producto.png");
            log("Detalle del producto cargado y capturado");


            WebElement btnAdd = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a.btn-success")));
            capturarElemento(btnAdd, "Evidencia/Ejercicio1/04_boton_addtocart.png");
            log("Capturado botón Add to cart individual");


            btnAdd.click();
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alerta = driver.switchTo().alert();
            log("Producto agregado al carrito. Alerta: " + alerta.getText());
            alerta.accept();


            wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("totalp")));
            Thread.sleep(1500);
            capturarPantalla(driver, "Evidencia/Ejercicio1/05_carrito.png");
            log("Carrito cargado y capturado");


            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button[data-target='#orderModal']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
            log("Formulario de orden abierto");


            driver.findElement(By.id("name")).sendKeys("Nicolas Quintana");
            driver.findElement(By.id("country")).sendKeys("Colombia");
            driver.findElement(By.id("city")).sendKeys("Mosquera");
            driver.findElement(By.id("card")).sendKeys("4111111111111111");
            driver.findElement(By.id("month")).sendKeys("12");
            driver.findElement(By.id("year")).sendKeys("2026");
            log("Datos de compra ingresados en el formulario");


            driver.findElement(By.cssSelector("#orderModal .btn-primary")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".sweet-alert")));
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio1/06_confirmacion.png");
            log("Compra confirmada. Confirmación capturada");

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