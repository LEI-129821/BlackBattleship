package iscteiul.ista.blackbattleship.testsuite129821.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.testsuite129821.pages.UserStory13Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste em Selenide para a User Story 13.
 */
class UserStory13SelenideTest {

    private UserStory13Page userStory13Page;

    /**
     * Configura o Selenide e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 5000;
        userStory13Page = new UserStory13Page();
    }

    /**
     * Executa o fluxo da US13 evitando interceção por backdrops ou elementos não alvo.
     */
    @Test
    void testUserStory13ShootTarget() {
        userStory13Page
                .openBattleship(1264, 691)
                .dismissOverlaysIfPresent()
                .hoverFirstButton()
                .clickSecondButtonIfAvailable()
                .shootTargetCellIfAvailable()
                .verifyOnPapergamesDomain();
    }
}