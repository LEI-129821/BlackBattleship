package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da User Story 05.
 * Executa os cenários das políticas usando {@link UserStory5}.
 */
public class UserStory5Test {

    private WebDriver driver;
    private UserStory5 page;

    /**
     * Inicia o browser e prepara o Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1280, 900));
        page = new UserStory5(driver);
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
     * Verifica o acesso à política de privacidade, aos termos e à política de
     * moderação.
     */
    @Test
    @DisplayName("US05 - Consultar políticas e condições")
    public void userCanOpenCommunityPolicies() {
        page.openHomePage();

        page.openPrivacyPolicy();
        assertTrue(page.getCurrentUrl().contains("/en/blog/privacy-policy"),
                "A política de privacidade deveria estar aberta: " + page.getCurrentUrl());

        page.returnToHomePage();
        page.openTermsAndConditions();
        assertTrue(page.getCurrentUrl().contains("/en/blog/terms-conditions"),
                "Os termos e condições deveriam estar abertos: " + page.getCurrentUrl());

        page.returnToHomePage();
        page.openContentModerationPolicy();
        assertTrue(page.getCurrentUrl().contains("/en/blog/content-moderation-policy"),
                "A política de moderação deveria estar aberta: " + page.getCurrentUrl());
    }
}
