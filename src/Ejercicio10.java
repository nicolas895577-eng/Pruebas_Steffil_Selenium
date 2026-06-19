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

public class Ejercicio10{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio10");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio10/log.txt", true);


        String nombre = "UsuarioPrueba";
        String email = "prueba_" + System.currentTimeMillis() + "@correo.com";

        try {

            driver.get("https://automationexercise.com/");
            log("Inicio del registro: Automation Exercise cargado");
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio10/01_pagina_inicio.png");


            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href='/login']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input[data-qa='signup-name']")));
            log("Página de registro/login abierta");


            WebElement campoNombre = driver.findElement(By.cssSelector("input[data-qa='signup-name']"));
            capturarElemento(campoNombre, "Evidencia/Ejercicio10/02_campo_nombre.png");
            campoNombre.sendKeys(nombre);
            log("Dato ingresado -> Nombre: " + nombre);


            WebElement campoEmail = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));
            capturarElemento(campoEmail, "Evidencia/Ejercicio10/03_campo_correo.png");
            campoEmail.sendKeys(email);
            log("Dato ingresado -> Correo: " + email);

            Thread.sleep(500);
            capturarPantalla(driver, "Evidencia/Ejercicio10/04_datos_ingresados.png");


            WebElement btnSignup = driver.findElement(By.cssSelector("button[data-qa='signup-button']"));
            capturarElemento(btnSignup, "Evidencia/Ejercicio10/05_boton_signup.png");
            log("Capturado botón signup individual");
            btnSignup.click();


            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_gender1")));
            log("Formulario de registro detallado cargado");


            driver.findElement(By.id("id_gender1")).click();
            driver.findElement(By.id("password")).sendKeys("ClaveDePrueba123");
            log("Contraseña ingresada (no se registra por seguridad)");

            driver.findElement(By.id("first_name")).sendKeys("Usuario");
            driver.findElement(By.id("last_name")).sendKeys("Prueba");
            driver.findElement(By.id("address1")).sendKeys("Calle Falsa 123");
            driver.findElement(By.id("state")).sendKeys("Bogota");
            driver.findElement(By.id("city")).sendKeys("Bogota");
            driver.findElement(By.id("zipcode")).sendKeys("110111");
            driver.findElement(By.id("mobile_number")).sendKeys("3001234567");
            log("Datos principales del formulario diligenciados");

            Thread.sleep(800);
            capturarPantalla(driver, "Evidencia/Ejercicio10/06_formulario_registro.png");
            log("Formulario de registro capturado. Registro iniciado correctamente (no se completa el envío final)");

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