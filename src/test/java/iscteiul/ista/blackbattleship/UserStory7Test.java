package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da User Story 7.
 * <p>
 * Contém o código JUnit que executa o cenário "Cliquei em Play online with a
 * random player, inseri o nickname e cliquei em Continue", originalmente gravado no Selenium IDE (teste
 * {@code UserStoryTest7} do ficheiro {@code TestSuite_129837.side}). Esta
 * classe não contém localizadores: limita-se a utilizar os métodos
 * disponibilizados pela Page Object Class {@link UserStory7}.
 * </p>
 *
 * @see UserStory7
 */
public class UserStory7Test {

    /** Nickname inserido no diálogo de registo (o valor gravado no Selenium IDE). */
    private static final String NICKNAME = "LEI-129837";

    /** Instância do WebDriver partilhada pelo teste. */
    private WebDriver driver;

    /** Page Object utilizado para interagir com a página web. */
    private UserStory7 page;

    /**
     * Inicializa o browser e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory7(driver);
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
     * clica em "Play online with a random player", insere o seu nickname no
     * diálogo de registo de convidado e clica em "Continue".
     * <p>
     * O cenário gravado não tinha nenhuma verificação. Verifica-se que o
     * diálogo que pede o nickname deixa de estar visível, o que indica que o
     * nickname foi aceite.
     * </p>
     */
    @Test
    @DisplayName("User Story 7 - Play online with a random player com nickname")
    public void userStory7_playOnlineWithRandomPlayer() {
        page.open();                               // abre a página, aceita cookies e "lê-a"
        page.clickPlayOnlineWithRandomPlayer();    // move o rato, hesita, clica e observa
        page.typeNickname(NICKNAME);               // escreve o nickname tecla a tecla
        page.clickContinue();                      // clica em Continue

        assertTrue(page.waitForNicknameDialogToClose(),
                "O diálogo do nickname deveria fechar depois de clicar em Continue.");
    }
}
