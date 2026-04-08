package com.narca.ui.tests;

import com.narca.ui.model.ClientData;
import com.narca.ui.pages.HomePage;
import com.narca.ui.pages.QuotingPage;
import com.narca.ui.support.ProductionClientFixtures;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProductionDataEntryTests extends BaseUiTest {

    @ParameterizedTest(name = "[{index}] Debe aceptar el llenado inicial para {1}")
    @MethodSource("com.narca.ui.support.ProductionClientFixtures#clients")
    void shouldAcceptProductionClientDataAtEntryStep(String identification, String fullName, ClientData clientData) {
        QuotingPage quotingPage = homePage.open().quotePlan(HomePage.TITULAR_SOLO);

        quotingPage.fillClientData(clientData)
                .acceptTerms()
                .assertIdentificationAccepted()
                .assertQuoteNowEnabled();
    }
}
