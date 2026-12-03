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
import iscteiul.ista.blackbattleship.testsuite124790.pages.UserStory23Page;

/**
 * Page Test Class da US23.
 *
 * <p>Executa a navegação pelas secções de avatares e emojis através da Page
 * Object {@link UserStory23Page}.</p>
 */
public class UserStory23SelenideTest {

    private static final String ALLURE_LISTENER = "allure-testsuite124790-us23";

    private UserStory23Page page;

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
        page = Selenide.page(UserStory23Page.class);
    }

    /** Fecha o browser após o cenário. */
    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    /** Verifica o acesso às secções de avatares e emojis. */
    @Test
    @DisplayName("US23 - Navegar pelas secções de avatares e emojis")
    public void userCanOpenAvatarAndEmojiSections() {
        page.openHomePage();
        page.openShop();

        page.openAvatars();
        assertTrue(page.getCurrentUrl().contains(UserStory23Page.AVATARS_PATH));

        page.returnToShop();
        page.openEmojis();
        assertTrue(page.getCurrentUrl().contains(UserStory23Page.EMOJIS_PATH));
    }
}
