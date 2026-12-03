package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da User Story 04.
 * Executa o cenário de navegação até às novidades usando {@link UserStory4}.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 page;

    /**
     * Inicia o browser e prepara o Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1280, 900));
        page = new UserStory4(driver);
    }

    /**
     * Fecha o browser após a execução do cenário.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifica que a ligação de novidades abre a página de changelog.
     */
    @Test
    @DisplayName("US04 - Consultar novidades e atualizações")
    public void userCanOpenChangelog() {
        page.openHomePage();
        page.openChangelog();

        assertTrue(page.getCurrentUrl().contains("/en/changelog"),
                "A página de novidades deveria estar aberta: " + page.getCurrentUrl());
    }
}
