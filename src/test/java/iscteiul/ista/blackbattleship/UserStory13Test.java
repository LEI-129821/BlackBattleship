package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Classe de teste JUnit para a User Story 13.
 */
class UserStory13Test {

    private WebDriver driver;
    private UserStory13 userStory13Page;

    /**
     * Inicializa o {@link WebDriver} e o Page Object antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        userStory13Page = new UserStory13(driver);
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
     * Executa o fluxo da US13 sem lançar exceções e valida o URL da aplicação.
     */
    @Test
    void testShootTargetCell() {
        userStory13Page.executeShotFlow();
        assertTrue(
                userStory13Page.getCurrentUrl().contains("papergames.io"),
                "O navegador deve manter-se no domínio papergames.io."
        );
    }
}