package iscteiul.ista.blackbattleship.testsuite129821.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.testsuite129821.pages.UserStory20Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste em Selenide para a User Story 20.
 */
class UserStory20SelenideTest {

    private UserStory20Page userStory20Page;

    /**
     * Configura o Selenide e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 5000;
        userStory20Page = new UserStory20Page();
    }

    /**
     * Executa o fluxo de acesso à lista de amigos (US20).
     */
    @Test
    void testUserStory20Friends() {
        userStory20Page
                .openBattleship(1264, 691)
                .openFriendsIfAvailable()
                .verifyOnPapergamesDomain();
    }
}