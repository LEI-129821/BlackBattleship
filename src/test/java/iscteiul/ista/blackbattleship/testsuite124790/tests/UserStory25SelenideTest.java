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
import iscteiul.ista.blackbattleship.testsuite124790.pages.UserStory25Page;

/**
 * Page Test Class da US25.
 *
 * <p>Executa a navegação até à loja e aos boosters através da Page Object
 * {@link UserStory25Page}.</p>
 */
public class UserStory25SelenideTest {

    private static final String ALLURE_LISTENER = "allure-testsuite124790-us25";

    private UserStory25Page page;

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
        page = Selenide.page(UserStory25Page.class);
    }

    /** Fecha o browser após o cenário. */
    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    /** Confirma o acesso à loja e aos pacotes de boosters. */
    @Test
    @DisplayName("US25 - Consultar loja e pacotes de boosters")
    public void userCanOpenShopAndBoosters() {
        page.openHomePage();
        page.openShop();
        assertTrue(page.getCurrentUrl().contains(UserStory25Page.SHOP_PATH));

        page.openBoosters();
        assertTrue(page.getCurrentUrl().contains(UserStory25Page.BOOSTERS_PATH));
    }
}
