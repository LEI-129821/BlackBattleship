package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de teste JUnit para a User Story 20.
 */
class UserStory20Test {

    private WebDriver driver;
    private UserStory20 userStory20Page;

    /**
     * Inicializa o {@link WebDriver} e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        userStory20Page = new UserStory20(driver);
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
     * Executa o fluxo da US20 e valida que o URL atual pertence ao Papergames.
     */
    @Test
    void testNavigateToFriends() {
        userStory20Page.executeFriendsNavigationFlow();
        assertTrue(
                userStory20Page.getCurrentUrl().contains("papergames.io"),
                "O navegador deve permanecer no domínio papergames.io."
        );
    }
}