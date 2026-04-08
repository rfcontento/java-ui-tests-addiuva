package com.narca.ui.tests;

import com.narca.ui.model.ClientData;
import com.narca.ui.pages.ClientDataPage;
import com.narca.ui.pages.HomePage;
import com.narca.ui.pages.QuotingPage;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProductionCheckoutReachabilityTests extends BaseUiTest {

    @ParameterizedTest(name = "[{index}] Debe llegar al ultimo paso previo a comprar para {1}")
    @MethodSource("com.narca.ui.support.ProductionClientFixtures#clients")
    void shouldReachLastUiStepBeforeFinalBuy(String identification, String fullName, ClientData clientData) {
        QuotingPage quotingPage = homePage.open()
                .quotePlan(HomePage.TITULAR_SOLO)
                .fillClientData(clientData)
                .acceptTerms()
                .clickQuoteNow()
                .waitForQuoteButtonsEnabled();

        ClientDataPage clientDataPage = quotingPage.openYearlyFlow();

        clientDataPage.assertYearlyTitle()
                .assertSummaryVisible()
                .assertBuyButtonVisible();
        clientDataPage.assertTextVisible("Datos de los beneficiarios");
        clientDataPage.assertTextVisible("Datos de facturación");
    }
}
