package iscteiul.ista.blackbattleship.testsuite129837.tests;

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
import iscteiul.ista.blackbattleship.testsuite129837.pages.UserStory24Page;

/**
 * Page Test Class da User Story 24 (versão Selenide).
 * <p>
 * Contém o código JUnit que executa o cenário "Cliquei em Gruppo - Pricing",
 * originalmente gravado no Selenium IDE (teste {@code UserStoryTest24} do
 * ficheiro {@code TestSuite_129837.side}). Esta classe não contém
 * localizadores: limita-se a utilizar os métodos disponibilizados pela Page
 * Object Class {@link UserStory24Page}, criada através do Page Factory do
 * Selenide ({@link Selenide#page(Class)}).
 * </p>
 *
 * @see UserStory24Page
 */
public class UserStory24SelenideTest {

    /** Nome com que o listener do Allure é registado no Selenide (tem de ser único). */
    private static final String ALLURE_LISTENER = "allure";

    /** Page Object utilizado para interagir com a página web. */
    private UserStory24Page page;

    /**
     * Regista o listener {@link AllureSelenide} no Selenide, uma única vez antes
     * dos testes da classe, para que as ações do Selenide (passos, capturas de
     * ecrã em caso de falha) sejam registadas no relatório Allure.
     */
    @BeforeAll
    public static void setUpAllure() {
        SelenideLogger.addListener(ALLURE_LISTENER, new AllureSelenide());
    }

    /**
     * Remove o listener do Allure depois dos testes da classe, para não
     * interferir com outras classes de teste.
     */
    @AfterAll
    public static void tearDownAllure() {
        SelenideLogger.removeListener(ALLURE_LISTENER);
    }

    /**
     * Configura o Selenide e cria o Page Object antes de cada teste. O browser
     * é aberto pelo Selenide quando é usado pela primeira vez.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10_000; // espera máxima (ms) por elementos e condições
        page = Selenide.page(UserStory24Page.class);
    }

    /**
     * Encerra o browser (e todos os seus separadores) após cada teste,
     * libertando os recursos.
     */
    @AfterEach
    public void tearDown() {
        page.humanPause(1000, 2000); // um humano não fecha o browser de imediato
        Selenide.closeWebDriver();
    }

    /**
     * Cenário: o utilizador abre a página do Battleship, aceita os cookies e
     * clica em "Pricing" (Gruppo). Verifica-se que o URL da página de destino
     * contém {@code /en/pricing/gruppo}, que é o destino da ligação gravada no
     * Selenium IDE.
     */
    @Test
    @DisplayName("User Story 24 (Selenide) - Clicar em Gruppo - Pricing")
    public void userStory24_clickPricing() {
        page.open();         // abre a página, aceita cookies e "lê-a" durante alguns segundos
        page.clickPricing(); // move o rato, hesita, clica e observa o resultado

        page.waitForUrlContaining(UserStory24Page.PRICING_URL_FRAGMENT);
        assertTrue(page.getCurrentUrl().contains(UserStory24Page.PRICING_URL_FRAGMENT),
                "O URL deveria conter '" + UserStory24Page.PRICING_URL_FRAGMENT
                        + "' após clicar em Pricing, mas é: " + page.getCurrentUrl());
    }
}
