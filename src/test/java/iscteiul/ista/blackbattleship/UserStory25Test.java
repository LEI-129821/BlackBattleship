package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da User Story 25.
 * Executa a navegação até à loja e aos pacotes de boosters usando
 * {@link UserStory25}.
 */
public class UserStory25Test {

    private WebDriver driver;
    private UserStory25 page;

    /**
     * Inicia o browser e prepara o Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1280, 900));
        page = new UserStory25(driver);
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
     * Verifica o acesso à loja e à secção de boosters.
     */
    @Test
    @DisplayName("US25 - Consultar loja e pacotes de boosters")
    public void userCanOpenShopAndBoosters() {
        page.openHomePage();
        page.openShop();
        assertTrue(page.getCurrentUrl().contains("/en/shop"),
                "A loja deveria estar aberta: " + page.getCurrentUrl());

        page.openBoosters();
        assertTrue(page.getCurrentUrl().contains("/en/shop/boosters"),
                "A secção de boosters deveria estar aberta: " + page.getCurrentUrl());
    }
}
