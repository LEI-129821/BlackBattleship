package iscteiul.ista.blackbattleship.testsuite129837.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
import iscteiul.ista.blackbattleship.testsuite129837.pages.UserStory16Page;

/**
 * Page Test Class da User Story 16 (versão Selenide).
 * <p>
 * Contém o código JUnit que executa o cenário de criação de um torneio
 * ("Create tournament", nome, descrição e "Create and share"), originalmente
 * gravado no Selenium IDE (teste {@code UserStoryTest16} do ficheiro
 * {@code TestSuite_129837.side}). Esta classe não contém localizadores:
 * limita-se a utilizar os métodos disponibilizados pela Page Object Class
 * {@link UserStory16Page}, criada através do Page Factory do Selenide
 * ({@link Selenide#page(Class)}).
 * </p>
 *
 * @see UserStory16Page
 */
public class UserStory16SelenideTest {

    /** Nome com que o listener do Allure é registado no Selenide (tem de ser único). */
    private static final String ALLURE_LISTENER = "allure";

    /** Nome do torneio (o valor gravado no Selenium IDE). */
    private static final String TOURNAMENT_NAME = "ES Cup";

    /** Descrição do torneio (o valor gravado no Selenium IDE). */
    private static final String TOURNAMENT_DESCRIPTION = "This is a Tournament test for ES Course";

    /** Page Object utilizado para interagir com a página web. */
    private UserStory16Page page;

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
        page = Selenide.page(UserStory16Page.class);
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
     * clica em "Create tournament", escreve o nome e a descrição do torneio e
     * clica em "Create and share".
     * <p>
     * O cenário gravado não tinha nenhuma verificação. Verifica-se que os
     * campos ficaram com o texto escrito antes de submeter. Depois de submeter,
     * a verificação é apenas mínima (o utilizador continua em papergames.io);
     * deve ser substituída por uma verificação do resultado esperado, assim que
     * se souber o que o site mostra depois de "Create and share".
     * </p>
     */
    @Test
    @DisplayName("User Story 16 (Selenide) - Criar torneio")
    public void userStory16_createTournament() {
        page.open();                                  // abre a página, aceita cookies e "lê-a"
        page.clickCreateTournament();                 // Create tournament
        page.enterTournamentName(TOURNAMENT_NAME);    // Tournament name
        page.clickAddDescription();                   // + Add a description
        page.enterDescription(TOURNAMENT_DESCRIPTION);

        assertEquals(TOURNAMENT_NAME, page.getTournamentNameValue(),
                "O campo do nome deveria conter o nome escrito.");
        assertEquals(TOURNAMENT_DESCRIPTION, page.getDescriptionValue(),
                "O campo da descrição deveria conter a descrição escrita.");

        page.clickCreateAndShare();                   // Create and share

        assertTrue(page.getCurrentUrl().contains("papergames.io"),
                "Depois de Create and share o utilizador deveria continuar em papergames.io, mas o URL é: "
                        + page.getCurrentUrl());
    }
}
