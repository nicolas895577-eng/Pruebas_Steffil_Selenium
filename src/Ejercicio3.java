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

public class Ejercicio3{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio3");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio3/log.txt", true);

        try {

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            log("Inicio: pantalla de login de OrangeHRM cargada");
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.name("username")));
            Thread.sleep(1000);
            capturarPantalla(driver, "Evidencia/Ejercicio3/01_login_inicial.png");


            WebElement campoUsuario = driver.findElement(By.name("username"));
            capturarElemento(campoUsuario, "Evidencia/Ejercicio3/02_campo_usuario.png");
            log("Capturado campo usuario individual");


            WebElement campoPassword = driver.findElement(By.name("password"));
            capturarElemento(campoPassword, "Evidencia/Ejercicio3/03_campo_password.png");
            log("Capturado campo contraseña individual");


            WebElement btnLogin = driver.findElement(By.cssSelector("button[type='submit']"));
            capturarElemento(btnLogin, "Evidencia/Ejercicio3/04_boton_login.png");
            log("Capturado botón login individual");


            campoUsuario.sendKeys("usuarioIncorrecto");
            campoPassword.sendKeys("claveIncorrecta123");
            log("Ingreso de datos: credenciales incorrectas digitadas");
            Thread.sleep(500);
            capturarPantalla(driver, "Evidencia/Ejercicio3/05_formulario_diligenciado.png");


            btnLogin.click();
            log("Intento de login realizado");


            WebElement mensajeError = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".oxd-alert-content-text")));
            Thread.sleep(500);
            capturarPantalla(driver, "Evidencia/Ejercicio3/06_mensaje_error.png");
            capturarElemento(mensajeError, "Evidencia/Ejercicio3/07_mensaje_error_individual.png");
            log("Error mostrado: " + mensajeError.getText());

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