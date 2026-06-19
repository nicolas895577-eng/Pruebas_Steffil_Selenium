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

public class Ejercicio7{

    static FileWriter logWriter;
    static WebDriver driver;
    static WebDriverWait wait;

    public static void main(String[] args) throws Exception {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio7");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio7/log.txt", true);

        try {

            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));
            log("Inicio: página principal de Demoblaze cargada");
            capturarPantalla(driver, "Evidencia/Ejercicio7/01_pagina_inicial.png");


            validarOpcion("Home", By.cssSelector("a.nav-link"),
                    "Evidencia/Ejercicio7/02_opcion_home.png",
                    "Evidencia/Ejercicio7/03_seleccion_home.png", true);


            validarOpcion("Contact", By.cssSelector("a[data-target='#exampleModal']"),
                    "Evidencia/Ejercicio7/04_opcion_contact.png",
                    "Evidencia/Ejercicio7/05_seleccion_contact.png", true);
            cerrarModal();


            validarOpcion("About us", By.cssSelector("a[data-target='#videoModal']"),
                    "Evidencia/Ejercicio7/06_opcion_about.png",
                    "Evidencia/Ejercicio7/07_seleccion_about.png", true);
            cerrarModal();


            validarOpcion("Cart", By.id("cartur"),
                    "Evidencia/Ejercicio7/08_opcion_cart.png",
                    "Evidencia/Ejercicio7/09_seleccion_cart.png", false);


            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-block")));


            validarOpcion("Log in", By.id("login2"),
                    "Evidencia/Ejercicio7/10_opcion_login.png",
                    "Evidencia/Ejercicio7/11_seleccion_login.png", true);

        } catch (Exception e) {
            log("ERROR: " + e.getMessage());
        } finally {
            logWriter.close();
            driver.quit();
        }
    }

    static void validarOpcion(String nombre, By selector, String rutaElemento,
                              String rutaPantalla, boolean capturarElem) throws Exception {
        WebElement opcion = wait.until(ExpectedConditions.elementToBeClickable(selector));
        if (capturarElem) {
            capturarElemento(opcion, rutaElemento);
            log("Capturada opción de menú individual: " + nombre);
        }
        opcion.click();
        log("Clic realizado en menú: " + nombre);
        Thread.sleep(1500);
        capturarPantalla(driver, rutaPantalla);
    }

    static void cerrarModal() throws Exception {
        try {
            WebElement cerrar = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".modal.show .close, .modal.show button.btn-secondary")));
            cerrar.click();
            Thread.sleep(1000);
        } catch (Exception e) {
            log("No se pudo cerrar el modal automáticamente: " + e.getMessage());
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