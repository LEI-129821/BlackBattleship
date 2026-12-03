package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da User Story 23.
 * Executa a navegação pelas secções de avatares e emojis usando
 * {@link UserStory23}.
 */
public class UserStory23Test {

    private WebDriver driver;
    private UserStory23 page;

    /**
     * Inicia o browser e prepara o Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1280, 900));
        page = new UserStory23(driver);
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
     * Verifica a navegação da loja para as secções de avatares e emojis.
     */
    @Test
    @DisplayName("US23 - Navegar pelas secções de avatares e emojis")
    public void userCanOpenAvatarAndEmojiSections() {
        page.openHomePage();
        page.openShop();

        page.openAvatars();
        assertTrue(page.getCurrentUrl().contains("/en/shop/avatars"),
                "A secção de avatares deveria estar aberta: " + page.getCurrentUrl());

        page.returnToShop();
        page.openEmojis();
        assertTrue(page.getCurrentUrl().contains("/en/shop/emojis"),
                "A secção de emojis deveria estar aberta: " + page.getCurrentUrl());
    }
}
