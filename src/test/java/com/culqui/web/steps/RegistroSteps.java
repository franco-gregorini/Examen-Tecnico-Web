package com.culqui.web.steps;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class RegistroSteps {

    @Cuando("voy a la pagina de registro")
    public void voyALaPaginaDeRegistro() {
        WebElement link = waitClickable(By.xpath("//a[contains(.,'Signup / Login')]"));
        clickRobust(link);
        waitVisible(By.xpath("//h2[contains(.,'New User Signup!') or contains(.,'Signup')]"));
    }

    @Cuando("registro un nuevo usuario")
    public void registroUnNuevoUsuario() {
        String unique = "testuser" + System.currentTimeMillis();
        Hooks.correoRegistrado = unique + "@example.com";

        WebElement name = waitVisible(By.cssSelector("input[data-qa='signup-name']"));
        WebElement email = Hooks.driver.findElement(By.cssSelector("input[data-qa='signup-email']"));
        WebElement signupBtn = Hooks.driver.findElement(By.cssSelector("button[data-qa='signup-button']"));
        name.sendKeys("TestUser");
        email.sendKeys(Hooks.correoRegistrado);
        signupBtn.click();

        if (isPresent(By.id("id_gender1"))) {
            Hooks.driver.findElement(By.id("id_gender1")).click();
        }

        waitVisible(By.id("password")).sendKeys(Hooks.claveRegistrada);

        if (isPresent(By.id("days"))) {
            new Select(Hooks.driver.findElement(By.id("days"))).selectByValue("10");
        }
        if (isPresent(By.id("months"))) {
            new Select(Hooks.driver.findElement(By.id("months"))).selectByValue("5");
        }
        if (isPresent(By.id("years"))) {
            new Select(Hooks.driver.findElement(By.id("years"))).selectByValue("1995");
        }

        Hooks.driver.findElement(By.id("first_name")).sendKeys("Test");
        Hooks.driver.findElement(By.id("last_name")).sendKeys("User");
        Hooks.driver.findElement(By.id("address1")).sendKeys("Street 1");

        if (isPresent(By.id("country"))) {
            new Select(Hooks.driver.findElement(By.id("country"))).selectByVisibleText("India");
        }

        Hooks.driver.findElement(By.id("city")).sendKeys("City");
        Hooks.driver.findElement(By.id("state")).sendKeys("State");
        Hooks.driver.findElement(By.id("zipcode")).sendKeys("00000");
        Hooks.driver.findElement(By.id("mobile_number")).sendKeys("1234567890");
        Hooks.driver.findElement(By.cssSelector("button[data-qa='create-account']")).click();
    }

    @Entonces("deberia ver confirmacion de cuenta creada")
    public void deberiaVerConfirmacionDeCuentaCreada() {
        boolean created = isPresent(By.xpath("//*[contains(text(),'ACCOUNT CREATED') or contains(text(),'Account Created')]"))
            || Hooks.driver.getPageSource().contains("ACCOUNT CREATED")
            || Hooks.driver.getPageSource().contains("Account Created");
        if (!created) {
            throw new AssertionError("Expected account created message");
        }

        if (isPresent(By.cssSelector("a[data-qa='continue-button']"))) {
            waitClickable(By.cssSelector("a[data-qa='continue-button']")).click();
        }
    }

    @Dado("que tengo un usuario registrado")
    public void tengoUnUsuarioRegistrado() {
        voyALaPaginaDeRegistro();
        registroUnNuevoUsuario();
        deberiaVerConfirmacionDeCuentaCreada();
    }

    private WebElement waitVisible(By by) {
        return Hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    private WebElement waitClickable(By by) {
        return Hooks.wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    private boolean isPresent(By by) {
        return !Hooks.driver.findElements(by).isEmpty();
    }

    private void clickRobust(WebElement element) {
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) Hooks.driver).executeScript(
                "document.querySelectorAll('iframe[id^=aswift_], iframe[title=\"Advertisement\"]').forEach(frame => frame.style.display='none');"
            );
            ((JavascriptExecutor) Hooks.driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            ((JavascriptExecutor) Hooks.driver).executeScript("arguments[0].click();", element);
        }
    }
}
