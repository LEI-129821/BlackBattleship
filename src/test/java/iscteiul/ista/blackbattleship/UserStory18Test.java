package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de teste JUnit para a User Story 18.
 */
class UserStory18Test {

    private WebDriver driver;
    private UserStory18 userStory18Page;

    /**
     * Inicializa o {@link WebDriver} e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        userStory18Page = new UserStory18(driver);
    }

    /**
     * Fecha o navegador após cada teste.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Executa o fluxo da US18 e valida que o URL atual é válido.
     */
    @Test
    void testNavigateToMyTournaments() {
        userStory18Page.executeMyTournamentsFlow();
        assertTrue(
                userStory18Page.getCurrentUrl().contains("papergames.io"),
                "O navegador deve manter-se no domínio papergames.io."
        );
    }
}