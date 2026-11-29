package iscteiul.ista.blackbattleship;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Page Test Class da User Story 24.
 * <p>
 * Contém o código JUnit que executa o cenário "Cliquei em Gruppo - Pricing",
 * originalmente gravado no Selenium IDE (teste {@code UserStoryTest24} do
 * ficheiro {@code TestSuite_129837.side}). Esta classe não contém
 * localizadores: limita-se a utilizar os métodos disponibilizados pela Page
 * Object Class {@link UserStory24}.
 * </p>
 *
 * @see UserStory24
 */
public class UserStory24Test {

    /** Instância do WebDriver partilhada pelo teste. */
    private WebDriver driver;

    /** Page Object utilizado para interagir com a página web. */
    private UserStory24 page;

    /**
     * Inicializa o browser e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory24(driver);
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
     * clica em "Pricing" (Gruppo). Verifica-se que o URL da página de destino
     * contém {@code /en/pricing/gruppo}, que é o destino da ligação gravada no
     * Selenium IDE.
     */
    @Test
    @DisplayName("User Story 24 - Clicar em Gruppo - Pricing")
    public void userStory24_clickPricing() {
        page.open();         // abre a página, aceita cookies e "lê-a" durante alguns segundos
        page.clickPricing(); // move o rato, hesita, clica e observa o resultado

        assertTrue(page.waitForUrlContains(UserStory24.PRICING_URL_FRAGMENT),
                "O URL deveria conter '" + UserStory24.PRICING_URL_FRAGMENT
                        + "' após clicar em Pricing, mas é: " + page.getCurrentUrl());
    }
}
