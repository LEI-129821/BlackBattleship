package iscteiul.ista.blackbattleship.testsuite129837.tests;

import static org.junit.jupiter.api.Assertions.assertFalse;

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
import iscteiul.ista.blackbattleship.testsuite129837.pages.UserStory7Page;

/**
 * Page Test Class da User Story 7 (versão Selenide).
 * <p>
 * Contém o código JUnit que executa o cenário "Cliquei em Play online with a
 * random player, inseri o nickname e cliquei em Continue", originalmente
 * gravado no Selenium IDE (teste {@code UserStoryTest7} do ficheiro
 * {@code TestSuite_129837.side}). Esta classe não contém localizadores:
 * limita-se a utilizar os métodos disponibilizados pela Page Object Class
 * {@link UserStory7Page}, criada através do Page Factory do Selenide
 * ({@link Selenide#page(Class)}).
 * </p>
 *
 * @see UserStory7Page
 */
public class UserStory7SelenideTest {

    /** Nome com que o listener do Allure é registado no Selenide (tem de ser único). */
    private static final String ALLURE_LISTENER = "allure";

    /** Nickname inserido no diálogo de registo (o valor gravado no Selenium IDE). */
    private static final String NICKNAME = "LEI-129837";

    /** Page Object utilizado para interagir com a página web. */
    private UserStory7Page page;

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
        page = Selenide.page(UserStory7Page.class);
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
     * Cenário: o utilizador abre a página do Battleship, aceita os cookies,
     * clica em "Play online with a random player", insere o seu nickname no
     * diálogo de registo de convidado e clica em "Continue".
     * <p>
     * O cenário gravado não tinha nenhuma verificação. Verifica-se que o
     * diálogo que pede o nickname deixa de estar visível, o que indica que o
     * nickname foi aceite.
     * </p>
     */
    @Test
    @DisplayName("User Story 7 (Selenide) - Play online with a random player com nickname")
    public void userStory7_playOnlineWithRandomPlayer() {
        page.open();                               // abre a página, aceita cookies e "lê-a"
        page.clickPlayOnlineWithRandomPlayer();    // move o rato, hesita, clica e observa
        page.typeNickname(NICKNAME);               // escreve o nickname tecla a tecla
        page.clickContinue();                      // clica em Continue

        page.waitForNicknameDialogToClose();
        assertFalse(page.isNicknameDialogDisplayed(),
                "O diálogo do nickname deveria fechar depois de clicar em Continue.");
    }
}
