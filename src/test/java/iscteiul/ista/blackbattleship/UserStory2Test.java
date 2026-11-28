package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da User Story 2.
 * <p>
 * Contém o código JUnit que executa o cenário "Cliquei em Game guides",
 * originalmente gravado no Selenium IDE (teste {@code UserStoryTest2} do
 * ficheiro {@code TestSuite_129837.side}). Esta classe não contém localizadores:
 * limita-se a utilizar os métodos disponibilizados pela Page Object Class
 * {@link UserStory2}.
 * </p>
 *
 * @see UserStory2
 */
public class UserStory2Test {

    /** Instância do WebDriver partilhada pelo teste. */
    private WebDriver driver;

    /** Page Object utilizado para interagir com a página web. */
    private UserStory2 page;

    /**
     * Inicializa o browser e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory2(driver);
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
     * Cenário: o utilizador abre a página do Battleship, aceita os cookies e
     * clica em "Game guides". Verifica-se que foi aberto o separador com a
     * secção de guias de jogo.
     */
    @Test
    @DisplayName("User Story 2 - Clicar em Game guides")
    public void userStory2_clickGameGuides() {
        page.open();            // abre a página, aceita cookies e "lê-a" durante alguns segundos
        page.clickGameGuides(); // move o rato, hesita, clica, muda para o novo separador e observa

        assertTrue(page.waitForUrlContains("/docs/game-guides/"),
                "O URL deveria conter '/docs/game-guides/' após clicar em Game guides, mas é: "
                        + page.getCurrentUrl());
    }
}
