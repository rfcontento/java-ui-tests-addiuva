package com.narca.ui.tests;

import com.narca.ui.driver.DriverFactory;
import com.narca.ui.pages.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseUiTest {
    protected WebDriver driver;
    protected HomePage homePage;

    @BeforeEach
    void setUp() {
        driver = DriverFactory.create();
        homePage = new HomePage(driver);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
