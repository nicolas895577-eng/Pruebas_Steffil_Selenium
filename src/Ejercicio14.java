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

public class Ejercicio14{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio14");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio14/log.txt", true);

        try {

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            Thread.sleep(1500);
            log("Inicio: pantalla de login de OrangeHRM cargada");
            capturarPantalla(driver, "Evidencia/Ejercicio14/01_login_completo.png");


            WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".orangehrm-login-branding img")));
            capturarElemento(logo, "Evidencia/Ejercicio14/02_logo.png");
            log("Elemento encontrado: logo");


            WebElement campoUsuario = driver.findElement(By.name("username"));
            capturarElemento(campoUsuario, "Evidencia/Ejercicio14/03_campo_usuario.png");
            log("Elemento encontrado: campo usuario");


            WebElement campoPassword = driver.findElement(By.name("password"));
            capturarElemento(campoPassword, "Evidencia/Ejercicio14/04_campo_password.png");
            log("Elemento encontrado: campo contraseña");


            WebElement btnLogin = driver.findElement(By.cssSelector("button[type='submit']"));
            capturarElemento(btnLogin, "Evidencia/Ejercicio14/05_boton_login.png");
            log("Elemento encontrado: botón login");


            WebElement enlaceRecuperacion = driver.findElement(
                    By.cssSelector(".orangehrm-login-forgot, .orangehrm-login-forgot p"));
            capturarElemento(enlaceRecuperacion, "Evidencia/Ejercicio14/06_enlace_recuperacion.png");
            log("Elemento encontrado: enlace de recuperación de contraseña");

            log("Validación completa: todos los elementos del formulario de login fueron encontrados");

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