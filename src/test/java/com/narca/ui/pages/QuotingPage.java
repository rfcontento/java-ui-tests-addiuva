package com.narca.ui.pages;

import com.narca.ui.model.ClientData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class QuotingPage extends BasePage {
    private static final By FIRST_NAME_INPUT = By.xpath("//input[@placeholder='Ej: Juan Carlos']");
    private static final By LAST_NAME_INPUT = By.xpath("//input[@placeholder='Ej: Pérez López']");
    private static final By IDENTIFICATION_INPUT = By.xpath("//input[@placeholder='Ej: 1712345678']");
    private static final By PHONE_INPUT = By.xpath("//input[@placeholder='Ejemplo: +593 987 654 321']");
    private static final By EMAIL_INPUT = By.xpath("//input[@placeholder='Ingresa tu correo electrónico']");
    private static final By TERMS_CHECKBOX = By.xpath("//input[@type='checkbox']");

    public QuotingPage(WebDriver driver) {
        super(driver);
    }

    public QuotingPage waitForLoaded() {
        waitForUrlContains("/product/quoting");
        visible(buttonByText("Ver mi cotización"));
        return this;
    }

    public QuotingPage fillClientData(ClientData clientData) {
        type(FIRST_NAME_INPUT, clientData.firstName());
        type(LAST_NAME_INPUT, clientData.lastName());
        type(IDENTIFICATION_INPUT, clientData.identification());
        type(PHONE_INPUT, clientData.phone());
        type(EMAIL_INPUT, clientData.email());
        return this;
    }

    public QuotingPage fillIdentification(String identification) {
        type(IDENTIFICATION_INPUT, identification);
        return this;
    }

    public QuotingPage acceptTerms() {
        click(TERMS_CHECKBOX);
        return this;
    }

    public QuotingPage clickQuoteNow() {
        click(buttonByText("Ver mi cotización"));
        return this;
    }

    public ClientDataPage openMonthlyFlow() {
        click(buttonByText("Comprar plan mensual"));
        ClientDataPage page = new ClientDataPage(driver);
        page.waitForLoaded();
        return page;
    }

    public ClientDataPage openYearlyFlow() {
        click(buttonByText("Comprar plan anual"));
        ClientDataPage page = new ClientDataPage(driver);
        page.waitForLoaded();
        return page;
    }

    public QuotingPage waitForQuoteButtonsEnabled() {
        wait.until(driver -> {
            boolean monthlyEnabled = visible(buttonByText("Comprar plan mensual")).isEnabled();
            boolean yearlyEnabled = visible(buttonByText("Comprar plan anual")).isEnabled();
            return monthlyEnabled && yearlyEnabled;
        });
        return this;
    }

    public QuotingPage assertValidationMessageVisible(String message) {
        assertTextVisible(message);
        return this;
    }

    public QuotingPage assertIdentificationAccepted() {
        assertTextNotVisible("La cédula tiene 10 dígitos, el RUC 13 dígitos.");
        assertTextNotVisible("Cédula o RUC inválido. Verifica que el número sea correcto según el SRI.");
        return this;
    }

    public QuotingPage assertQuoteNowEnabled() {
        assertButtonEnabled("Ver mi cotización");
        return this;
    }
}
