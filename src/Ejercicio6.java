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

public class Ejercicio6 {

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio6");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio6/log.txt", true);

        try {

            driver.get("https://automationexercise.com/");
            log("Inicio: Automation Exercise cargado");
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href='/contact_us']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input[name='name']")));
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio6/01_pagina_contacto.png");
            log("Página Contact Us abierta y capturada");


            WebElement campoNombre = driver.findElement(By.cssSelector("input[name='name']"));
            capturarElemento(campoNombre, "Evidencia/Ejercicio6/02_campo_nombre.png");
            campoNombre.sendKeys("Juan Perez");
            log("Campo nombre diligenciado: Juan Perez");


            WebElement campoEmail = driver.findElement(By.cssSelector("input[name='email']"));
            capturarElemento(campoEmail, "Evidencia/Ejercicio6/03_campo_email.png");
            campoEmail.sendKeys("juan.perez@correo.com");
            log("Campo email diligenciado: juan.perez@correo.com");


            WebElement campoAsunto = driver.findElement(By.cssSelector("input[name='subject']"));
            capturarElemento(campoAsunto, "Evidencia/Ejercicio6/04_campo_asunto.png");
            campoAsunto.sendKeys("Consulta de prueba");
            log("Campo asunto diligenciado: Consulta de prueba");


            WebElement campoMensaje = driver.findElement(By.cssSelector("textarea[name='message']"));
            capturarElemento(campoMensaje, "Evidencia/Ejercicio6/05_campo_mensaje.png");
            campoMensaje.sendKeys("Este es un mensaje de prueba automatizado con Selenium.");
            log("Campo mensaje diligenciado");

            Thread.sleep(500);
            capturarPantalla(driver, "Evidencia/Ejercicio6/06_formulario_lleno.png");
            log("Formulario completo capturado");


            WebElement btnEnviar = driver.findElement(By.cssSelector("input[name='submit']"));
            capturarElemento(btnEnviar, "Evidencia/Ejercicio6/07_boton_enviar.png");
            log("Capturado botón enviar individual");
            btnEnviar.click();


            try {
                wait.until(ExpectedConditions.alertIsPresent());
                Alert alerta = driver.switchTo().alert();
                log("Alerta de confirmación: " + alerta.getText());
                alerta.accept();
            } catch (Exception ignore) {
                log("No apareció alerta de confirmación");
            }


            WebElement mensajeFinal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".status.alert.alert-success")));
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio6/08_mensaje_final.png");
            log("Mensaje final mostrado: " + mensajeFinal.getText());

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