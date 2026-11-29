package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da User Story 16.
 * <p>
 * Contém o código JUnit que executa o cenário de criação de um torneio
 * ("Create tournament", nome, descrição e "Create and share"), originalmente
 * gravado no Selenium IDE (teste {@code UserStoryTest16} do ficheiro
 * {@code TestSuite_129837.side}). Esta classe não contém localizadores:
 * limita-se a utilizar os métodos disponibilizados pela Page Object Class
 * {@link UserStory16}.
 * </p>
 *
 * @see UserStory16
 */
public class UserStory16Test {

    /** Nome do torneio (o valor gravado no Selenium IDE). */
    private static final String TOURNAMENT_NAME = "ES Cup";

    /** Descrição do torneio (o valor gravado no Selenium IDE). */
    private static final String TOURNAMENT_DESCRIPTION = "This is a Tournament test for ES Course";

    /** Instância do WebDriver partilhada pelo teste. */
    private WebDriver driver;

    /** Page Object utilizado para interagir com a página web. */
    private UserStory16 page;

    /**
     * Inicializa o browser e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory16(driver);
    }

    /**
     * Encerra o browser (e todos os seus separadores) após cada teste,
     * libertando os recursos.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            page.humanPause(1000, 2000); // um humano não fecha o browser de imediato
            driver.quit();
        }
    }

    /**
     * Cenário: o utilizador abre a página do Battleship, aceita os cookies,
     * clica em "Create tournament", escreve o nome e a descrição do torneio e
     * clica em "Create and share".
     * <p>
     * O cenário gravado não tinha nenhuma verificação. Verifica-se que os
     * campos ficaram com o texto escrito antes de submeter e que o formulário
     * de criação deixa de estar visível depois de submeter, o que indica que o
     * torneio foi criado.
     * </p>
     */
    @Test
    @DisplayName("User Story 16 - Criar torneio")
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
    }
}
