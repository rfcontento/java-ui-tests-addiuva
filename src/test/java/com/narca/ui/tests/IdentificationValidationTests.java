package com.narca.ui.tests;

import com.narca.ui.pages.HomePage;
import com.narca.ui.pages.QuotingPage;
import com.narca.ui.support.TestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class IdentificationValidationTests extends BaseUiTest {
    private QuotingPage quotingPage;

    @BeforeEach
    void openQuotingPage() {
        quotingPage = homePage.open().quotePlan(HomePage.TITULAR_SOLO);
    }

    @Test
    void shouldRejectIdentificationShorterThanTenDigits() {
        quotingPage.fillIdentification("123456789")
                .assertValidationMessageVisible("La cédula tiene 10 dígitos, el RUC 13 dígitos.");
    }

    @Test
    void shouldRejectIdentificationWithElevenDigits() {
        quotingPage.fillIdentification("12345678901")
                .assertValidationMessageVisible("La cédula tiene 10 dígitos, el RUC 13 dígitos.");
    }

    @Test
    void shouldRejectInvalidCedula() {
        quotingPage.fillIdentification(TestData.invalidCedula())
                .assertValidationMessageVisible("Cédula o RUC inválido. Verifica que el número sea correcto según el SRI.");
    }

    @Test
    void shouldAllowValidCedulaWithoutShowingError() {
        quotingPage.fillIdentification(TestData.validCedula("171234567"));
        quotingPage.assertButtonDisabled("Ver mi cotización");
    }

    @Test
    void shouldAllowValidNaturalRucWithoutShowingError() {
        quotingPage.fillIdentification(TestData.validNaturalRuc());
        quotingPage.assertButtonDisabled("Ver mi cotización");
    }
}
