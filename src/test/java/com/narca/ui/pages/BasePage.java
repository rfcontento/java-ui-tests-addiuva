package com.narca.ui.pages;

import com.narca.ui.config.TestConfig;
import java.time.Duration;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.timeoutSeconds()));
    }

    protected void open(String relativePath) {
        driver.get(TestConfig.baseUrl() + relativePath);
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        clickable(locator).click();
    }

    protected void type(By locator, String value) {
        WebElement input = visible(locator);
        input.click();
        input.sendKeys(Keys.chord(Keys.COMMAND, "a"));
        input.sendKeys(Keys.DELETE);
        input.sendKeys(value);
        input.sendKeys(Keys.TAB);
    }

    protected boolean isVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException ex) {
            return false;
        }
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    protected void waitForText(String text) {
        visible(By.xpath("//*[contains(normalize-space(.),\"" + text + "\")]"));
    }

    public void assertTextVisible(String text) {
        Assertions.assertTrue(
                isVisible(By.xpath("//*[contains(normalize-space(.),\"" + text + "\")]")),
                "No se encontro el texto esperado: " + text);
    }

    public void assertTextNotVisible(String text) {
        Assertions.assertFalse(
                isPresent(By.xpath("//*[contains(normalize-space(.),\"" + text + "\")]")),
                "Se encontro un texto no esperado: " + text);
    }

    public void assertButtonEnabled(String text) {
        By locator = buttonByText(text);
        WebElement button = visible(locator);
        Assertions.assertTrue(button.isEnabled(), "El boton '" + text + "' deberia estar habilitado.");
    }

    public void assertButtonDisabled(String text) {
        By locator = buttonByText(text);
        WebElement button = visible(locator);
        Assertions.assertFalse(button.isEnabled(), "El boton '" + text + "' deberia estar deshabilitado.");
    }

    protected By buttonByText(String text) {
        return By.xpath("//button[normalize-space(.)=\"" + text + "\" or .//span[normalize-space(.)=\"" + text + "\"]]");
    }

    protected By inputByPlaceholder(String placeholder) {
        return By.xpath("//input[@placeholder=\"" + placeholder + "\"]");
    }
}
