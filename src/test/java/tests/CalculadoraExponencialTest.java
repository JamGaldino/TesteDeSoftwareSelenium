package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalculadoraExponencialTest {

    private WebDriver driver;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    public String calcularExponencial(String base, String expoente) throws InterruptedException {
        // 1. Acessar página
        driver.get("https://www.calculadoraonline.com.br/basica");

        // 2. Clicar no botão x^n
        WebElement botaoExponencial = driver.findElement(By.id("b31"));
        botaoExponencial.click();

        // 3. Digitar base (x)
        WebElement inputBase = driver.findElement(By.id("cx31_0"));
        inputBase.clear();
        inputBase.sendKeys(base);

        // 4. Digitar expoente (n)
        WebElement inputExpoente = driver.findElement(By.id("cx31_1"));
        inputExpoente.clear();
        inputExpoente.sendKeys(expoente);

        // 5. Clicar em calcular - usando class
        WebElement btnCalcular = driver.findElement(By.cssSelector("button.uk-button.uk-button-default"));
        btnCalcular.click();

        // 6. Capturar resultado via getAttribute("value")
        WebElement inputResultado = driver.findElement(By.id("TIExp"));
        return inputResultado.getAttribute("value");
    }

    @Test
    public void testeBase2Expoente3() throws InterruptedException {
        String esperado = "8";
        String resultado = calcularExponencial("2", "3");
        Assert.assertEquals(esperado, resultado);
    }
    @Test
    public void testeBase5Expoente0() throws InterruptedException {
        String esperado = "1";
        String resultado = calcularExponencial("5", "0");
        Assert.assertEquals(esperado, resultado);
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
