package com.culqui.web.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Hooks {

    public static WebDriver driver;
    public static WebDriverWait wait;
    public static String correoRegistrado;
    public static String claveRegistrada = "Test@1234";
    public static boolean usoCredencialesVacias;

    @Before
    public void abrirNavegador() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        if (!"true".equals(System.getProperty("showBrowser"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        usoCredencialesVacias = false;
        correoRegistrado = null;
    }

    @After
    public void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
        driver = null;
        wait = null;
    }
}
