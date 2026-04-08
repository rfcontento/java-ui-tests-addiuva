package com.narca.ui.tests;

import com.narca.ui.pages.HomePage;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class PlanSelectionTests extends BaseUiTest {

    @ParameterizedTest(name = "Debe navegar a cotizacion al seleccionar: {0}")
    @ValueSource(strings = {
            HomePage.TITULAR_SOLO,
            HomePage.TITULAR_MAS_UNO,
            HomePage.TITULAR_FAMILIA
    })
    void shouldNavigateToQuotingWhenSelectingPlan(String planName) {
        homePage.open()
                .quotePlan(planName)
                .assertTextVisible("Cuéntanos sobre ti");
    }
}
