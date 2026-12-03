package iscteiul.ista.blackbattleship;


import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de teste JUnit para a User Story 19.
 */
class UserStory19Test {

    private WebDriver driver;
    private UserStory19 userStory19Page;

    /**
     * Inicializa o {@link WebDriver} e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        userStory19Page = new UserStory19(driver);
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
     * Executa o fluxo da US19 e verifica que a navegação permanece no domínio do Papergames.
     */
    @Test
    void testNavigateToMatchHistory() {
        userStory19Page.executeHistoryNavigationFlow();
        assertTrue(
                userStory19Page.getCurrentUrl().contains("papergames.io"),
                "O navegador deve permanecer no domínio papergames.io."
        );
    }
}