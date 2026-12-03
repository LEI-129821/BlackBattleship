package iscteiul.ista.blackbattleship.testsuite129821.tests;


import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.testsuite129821.pages.UserStory18Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste em Selenide para a User Story 18.
 */
class UserStory18SelenideTest {

    private UserStory18Page userStory18Page;

    /**
     * Configura o Selenide e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 5000;
        userStory18Page = new UserStory18Page();
    }

    /**
     * Executa o fluxo da secção de torneios (US18).
     */
    @Test
    void testUserStory18MyTournaments() {
        userStory18Page
                .openBattleship(1264, 691)
                .hoverAvailableControls()
                .openMyTournamentsIfAvailable()
                .verifyOnPapergamesDomain();
    }
}
