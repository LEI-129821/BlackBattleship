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
import iscteiul.ista.blackbattleship.testsuite124790.pages.UserStory4Page;

/**
 * Page Test Class da US04.
 *
 * <p>Executa a navegação ao changelog recorrendo à Page Object
 * {@link UserStory4Page}, sem conhecer os localizadores da página.</p>
 */
public class UserStory4SelenideTest {

    private static final String ALLURE_LISTENER = "allure-testsuite124790-us04";

    private UserStory4Page page;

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
        page = Selenide.page(UserStory4Page.class);
    }

    /** Fecha o browser após o cenário. */
    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    /** Confirma o acesso às novidades e atualizações. */
    @Test
    @DisplayName("US04 - Consultar novidades e atualizações")
    public void userCanOpenChangelog() {
        page.openHomePage();
        page.openChangelog();

        assertTrue(page.getCurrentUrl().contains(UserStory4Page.CHANGELOG_PATH),
                "O URL deveria conter " + UserStory4Page.CHANGELOG_PATH);
    }
}
