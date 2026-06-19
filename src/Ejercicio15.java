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

public class Ejercicio15{

    static FileWriter logWriter;

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        File carpeta = new File("Evidencia/Ejercicio15");
        if (!carpeta.exists()) carpeta.mkdirs();
        logWriter = new FileWriter("Evidencia/Ejercicio15/log.txt", true);


        String usuario = "Admin";
        String password = "admin123";

        try {

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            Thread.sleep(1500);
            log("Inicio: pantalla de login de OrangeHRM cargada");
            capturarPantalla(driver, "Evidencia/Ejercicio15/01_login.png");


            driver.findElement(By.name("username")).sendKeys(usuario);
            driver.findElement(By.name("password")).sendKeys(password);
            log("Datos ingresados -> Usuario: " + usuario);
            Thread.sleep(500);
            capturarPantalla(driver, "Evidencia/Ejercicio15/02_datos_ingresados.png");


            WebElement btnLogin = driver.findElement(By.cssSelector("button[type='submit']"));
            capturarElemento(btnLogin, "Evidencia/Ejercicio15/03_boton_login.png");
            log("Capturado botón login individual");
            btnLogin.click();


            WebElement tituloDashboard = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".oxd-topbar-header-breadcrumb h6")));
            Thread.sleep(2000);
            log("Autenticación exitosa. Panel principal cargado.");
            capturarPantalla(driver, "Evidencia/Ejercicio15/04_panel_principal.png");


            capturarElemento(tituloDashboard, "Evidencia/Ejercicio15/05_titulo_dashboard.png");
            log("Título del dashboard: " + tituloDashboard.getText());


            WebElement menuLateral = driver.findElement(By.cssSelector(".oxd-sidepanel"));
            capturarElemento(menuLateral, "Evidencia/Ejercicio15/06_menu_lateral.png");
            log("Capturado menú lateral individual. Carga del panel confirmada.");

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