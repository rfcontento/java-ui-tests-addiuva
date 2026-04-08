package com.narca.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    public static final String TITULAR_SOLO = "Titular Solo";
    public static final String TITULAR_MAS_UNO = "Titular + 1";
    public static final String TITULAR_FAMILIA = "Titular + Familia";

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        open("/product/home");
        waitForLoaded();
        return this;
    }

    public HomePage waitForLoaded() {
        waitForText("Productos");
        visible(buttonByText("Cotizar"));
        return this;
    }

    public QuotingPage quotePlan(String planName) {
        By planButton = By.xpath(
                "//h3[contains(normalize-space(),\"" + planName + "\")]" +
                        "/ancestor::div[contains(@class,'group')][1]" +
                        "//button[.//span[normalize-space()=\"Cotizar\"]]");
        click(planButton);
        QuotingPage quotingPage = new QuotingPage(driver);
        quotingPage.waitForLoaded();
        return quotingPage;
    }
}
