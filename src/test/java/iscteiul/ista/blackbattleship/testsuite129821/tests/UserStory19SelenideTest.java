package iscteiul.ista.blackbattleship.testsuite129821.tests;


import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.testsuite129821.pages.UserStory19Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe de teste em Selenide para a User Story 19.
 */
class UserStory19SelenideTest {

    private UserStory19Page userStory19Page;

    /**
     * Configura o Selenide e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 5000;
        userStory19Page = new UserStory19Page();
    }

    /**
     * Executa o fluxo de navegação para o histórico (US19).
     */
    @Test
    void testUserStory19History() {
        userStory19Page
                .openBattleship(1264, 691)
                .navigateToHistoryIfAvailable()
                .verifyOnPapergamesDomain();
    }
}
