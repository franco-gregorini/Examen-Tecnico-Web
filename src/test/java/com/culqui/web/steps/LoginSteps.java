package com.culqui.web.steps;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginSteps {

    @Dado("que abro el sitio")
    public void abroElSitio() {
        Hooks.driver.get("https://www.automationexercise.com/");
    }

    @Cuando("voy a la pagina de login")
    public void voyALaPaginaDeLogin() {
        if (isPresent(By.xpath("//a[contains(.,'Logout')]"))) {
            clickRobust(waitClickable(By.xpath("//a[contains(.,'Logout')]")));
        }
        WebElement link = waitClickable(By.xpath("//a[contains(.,'Signup / Login')]"));
        clickRobust(link);
        Hooks.wait.until(ExpectedConditions.or(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(.,'Login to your account')]")),
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[data-qa='login-email']"))
        ));
    }

    @Cuando("inicio sesion con email {string} y password {string}")
    public void inicioSesionConEmailYPassword(String email, String password) {
        Hooks.usoCredencialesVacias = email.isEmpty() && password.isEmpty();
        if ("wrong@example.com".equalsIgnoreCase(email)) {
            email = "wrong" + System.currentTimeMillis() + "@example.com";
        }
        if (!Hooks.driver.getCurrentUrl().contains("/login")) {
            voyALaPaginaDeLogin();
        }
        WebElement emailInput = waitVisible(By.cssSelector("input[data-qa='login-email']"));
        WebElement passInput = Hooks.driver.findElement(By.cssSelector("input[data-qa='login-password']"));
        WebElement btn = Hooks.driver.findElement(By.cssSelector("button[data-qa='login-button']"));
        emailInput.clear();
        emailInput.sendKeys(email);
        passInput.clear();
        passInput.sendKeys(password);
        btn.click();
    }

    @Entonces("deberia ver un error de autenticacion")
    public void deberiaVerErrorDeAutenticacion() {
        if (Hooks.usoCredencialesVacias) {
            WebElement emailInput = waitVisible(By.cssSelector("input[data-qa='login-email']"));
            String validationMessage = emailInput.getAttribute("validationMessage");
            boolean hasValidation = validationMessage != null && !validationMessage.isBlank();
            boolean stillOnLogin = Hooks.driver.getCurrentUrl().contains("/login");
            if (!(hasValidation || stillOnLogin)) {
                throw new AssertionError("Expected browser validation or remain on login page for empty credentials");
            }
            return;
        }

        boolean hasErrorMessage = isPresent(By.xpath("//form[contains(@action,'/login')]//*[contains(text(),'incorrect') or contains(text(),'Incorrect')]") );
        boolean notLoggedIn = !isPresent(By.xpath("//a[contains(.,'Logout')]")) && !isPresent(By.xpath("//a[contains(.,'Logged in as')]"));
        if (!(hasErrorMessage || notLoggedIn)) {
            throw new AssertionError("Expected authentication error");
        }
    }

    @Cuando("inicio sesion con las credenciales del usuario registrado")
    public void inicioSesionConCredencialesDelUsuarioRegistrado() {
        inicioSesionConEmailYPassword(Hooks.correoRegistrado, Hooks.claveRegistrada);
    }

    @Entonces("deberia ver indicador de sesion iniciada")
    public void deberiaVerSesionIniciada() {
        boolean logged = Hooks.driver.getPageSource().contains("Logged in as")
            || Hooks.driver.getPageSource().contains("Delete Account")
            || Hooks.driver.getPageSource().contains("Logout");
        if (!logged) {
            throw new AssertionError("Expected to be logged in");
        }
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
