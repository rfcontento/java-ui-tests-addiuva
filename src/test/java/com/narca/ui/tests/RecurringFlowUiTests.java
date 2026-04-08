package com.narca.ui.tests;

import com.narca.ui.model.ClientData;
import com.narca.ui.pages.ClientDataPage;
import com.narca.ui.pages.HomePage;
import com.narca.ui.pages.QuotingPage;
import com.narca.ui.support.TestData;
import org.junit.jupiter.api.Test;

public class RecurringFlowUiTests extends BaseUiTest {

    @Test
    void shouldOpenMonthlyPurchaseFlow() {
        ClientData clientData = TestData.validClient();

        ClientDataPage clientDataPage = prepareQuotedPlan(clientData).openMonthlyFlow();

        clientDataPage.assertMonthlyTitle()
                .assertSummaryVisible();
    }

    @Test
    void shouldOpenYearlyPurchaseFlow() {
        ClientData clientData = TestData.validClient();

        ClientDataPage clientDataPage = prepareQuotedPlan(clientData).openYearlyFlow();

        clientDataPage.assertYearlyTitle()
                .assertSummaryVisible();
    }

    @Test
    void shouldReturnToQuotingFromClientData() {
        ClientData clientData = TestData.validClient();

        prepareQuotedPlan(clientData)
                .openYearlyFlow()
                .goBack()
                .assertTextVisible("Detalle de tu cotización");
    }

    private QuotingPage prepareQuotedPlan(ClientData clientData) {
        return homePage.open()
                .quotePlan(HomePage.TITULAR_SOLO)
                .fillClientData(clientData)
                .acceptTerms()
                .clickQuoteNow()
                .waitForQuoteButtonsEnabled();
    }
}
