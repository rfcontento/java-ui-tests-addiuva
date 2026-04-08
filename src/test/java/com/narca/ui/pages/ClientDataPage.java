package com.narca.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClientDataPage extends BasePage {
    private static final By BACK_CONTROL = By.xpath("//*[contains(normalize-space(.),'Regresar')]");

    public ClientDataPage(WebDriver driver) {
        super(driver);
    }

    public ClientDataPage waitForLoaded() {
        waitForUrlContains("/product/client-data");
        assertTextVisible("Datos de facturación");
        assertTextVisible("Resumen de tu compra");
        return this;
    }

    public ClientDataPage assertSummaryVisible() {
        assertTextVisible("Monto neto");
        assertTextVisible("IVA");
        assertTextVisible("Total a pagar");
        return this;
    }

    public ClientDataPage assertBuyButtonVisible() {
        assertButtonEnabled("Comprar");
        return this;
    }

    public ClientDataPage assertMonthlyTitle() {
        assertTextVisible("MENSUAL");
        return this;
    }

    public ClientDataPage assertYearlyTitle() {
        assertTextVisible("ANUAL");
        return this;
    }

    public QuotingPage goBack() {
        click(BACK_CONTROL);
        QuotingPage page = new QuotingPage(driver);
        page.waitForLoaded();
        return page;
    }
}
