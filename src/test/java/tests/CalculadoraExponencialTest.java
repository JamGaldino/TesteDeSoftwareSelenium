package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalculadoraExponencialTest {

    private WebDriver driver;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup(); //preparação e configuração do driver do navegador
        driver = new ChromeDriver(); //inicializa uma nova instância do navegador Google Chrome
        driver.manage().window().maximize(); //redimensiona a janela do navegador para ocupar a tela inteira.
    }

    public String calcularExponencial(String base, String expoente) throws InterruptedException {
        // Acessando a página co a url
        driver.get("https://www.calculadoraonline.com.br/basica");

        // acionado o botão x^n pelo id da div
        WebElement botaoExponencial = driver.findElement(By.id("b31"));
        botaoExponencial.click();

        // digitando o valor base (x)
        WebElement inputBase = driver.findElement(By.id("cx31_0"));
        inputBase.clear(); // limpa se houver um texto pré-existente
        inputBase.sendKeys(base);

        // digitando o valor expoente (n)
        WebElement inputExpoente = driver.findElement(By.id("cx31_1"));
        inputExpoente.clear(); // limpa se houver um texto pré-existente
        inputExpoente.sendKeys(expoente);

        // acionando o botão calcular (=)
        WebElement btnCalcular = driver.findElement(By.cssSelector("button.uk-button.uk-button-default"));
        btnCalcular.click();

        // pegando o resultado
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
    public void testeBase7Expoente0() throws InterruptedException {
        String esperado = "1";
        String resultado = calcularExponencial("7", "0");
        Assert.assertEquals(esperado, resultado);
    }
    @Test
    public void testeBase0Expoente5() throws InterruptedException {
        String esperado = "0";
        String resultado = calcularExponencial("0", "5");
        Assert.assertEquals(esperado, resultado);
    }
    @Test
    public void testeBaseNegativa2Expoente3() throws InterruptedException {
        String esperado = "-8";
        String resultado = calcularExponencial("-2", "3");
        Assert.assertEquals(esperado, resultado);
    }



    @After
    public void teardown() {
        driver.quit();
    }
}
