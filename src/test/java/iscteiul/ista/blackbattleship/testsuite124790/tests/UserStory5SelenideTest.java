package iscteiul.ista.blackbattleship.testsuite124790.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;

import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.testsuite124790.pages.UserStory5Page;

/**
 * Page Test Class da US05.
 *
 * <p>Executa os cenários das três políticas recorrendo à Page Object
 * {@link UserStory5Page}.</p>
 */
public class UserStory5SelenideTest {

    private static final String ALLURE_LISTENER = "allure-testsuite124790-us05";

    private UserStory5Page page;

    /** Regista o listener do Allure para recolher ações Selenide. */
    @BeforeAll
    public static void setUpAllure() {
        SelenideLogger.addListener(ALLURE_LISTENER, new AllureSelenide());
    }

    /** Remove o listener para não interferir com outras suites. */
    @AfterAll
    public static void tearDownAllure() {
        SelenideLogger.removeListener(ALLURE_LISTENER);
    }

    /** Configura o browser e cria a Page Object via Page Factory. */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1280x900";
        Configuration.timeout = 10_000;
        page = Selenide.page(UserStory5Page.class);
    }

    /** Fecha o browser após o cenário. */
    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    /** Verifica o acesso à privacidade, aos termos e à moderação. */
    @Test
    @DisplayName("US05 - Consultar políticas e condições")
    public void userCanOpenCommunityPolicies() {
        page.openHomePage();

        page.openPrivacyPolicy();
        assertTrue(page.getCurrentUrl().contains(UserStory5Page.PRIVACY_PATH));

        page.returnToHomePage();
        page.openTermsAndConditions();
        assertTrue(page.getCurrentUrl().contains(UserStory5Page.TERMS_PATH));

        page.returnToHomePage();
        page.openContentModerationPolicy();
        assertTrue(page.getCurrentUrl().contains(UserStory5Page.MODERATION_PATH));
    }
}
