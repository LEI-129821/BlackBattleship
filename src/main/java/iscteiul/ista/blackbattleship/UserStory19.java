package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para o cenário da User Story 19 (aceder ao histórico de partidas
 * a partir da página da Batalha Naval no Papergames.io).
 */
public class UserStory19 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;

    /** Localizador CSS para o rótulo colapsável da opção de histórico. */
    private final By historyLabelCss = By.cssSelector(".cdk-focused > .hide-if-collapsed");

    /** Localizador XPath para o texto "History". */
    private final By historyTextXpath = By.xpath("//span[contains(.,'History')]");

    /** Localizador XPath para a ligação do histórico de partidas. */
    private final By historyLinkXpath = By.xpath("//a[contains(@href, '/en/match-history')]");

    /**
     * Construtor da classe {@code UserStory19}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory19(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.actions = new Actions(driver);
    }

    /**
     * Abre a página da Batalha Naval e define o tamanho da janela.
     *
     * @param width  largura em píxeis
     * @param height altura em píxeis
     */
    public void openBattleshipWithSize(int width, int height) {
        driver.get(BASE_URL);
        driver.manage().window().setSize(new Dimension(width, height));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
    }

    /**
     * Tenta clicar na opção "History" caso esteja visível e clicável na página.
     *
     * @return {@code true} se o clique foi efetuado, {@code false} caso contrário
     */
    public boolean clickHistoryIfAvailable() {
        WebElement element = findClickableElement(historyTextXpath, historyLabelCss);
        if (element != null) {
            element.click();
            return true;
        }
        return false;
    }

    /**
     * Tenta mover o rato sobre a ligação de histórico caso exista no DOM.
     */
    public void hoverOverHistoryLinkIfPresent() {
        if (!driver.findElements(historyLinkXpath).isEmpty()) {
            WebElement link = driver.findElements(historyLinkXpath).get(0);
            actions.moveToElement(link).perform();
        }
    }

    /**
     * Obtém o URL atual do navegador.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Executa o fluxo da User Story 19 de forma segura.
     */
    public void executeHistoryNavigationFlow() {
        openBattleshipWithSize(1264, 691);
        clickHistoryIfAvailable();
        hoverOverHistoryLinkIfPresent();
    }

    /**
     * Procura o primeiro localizador que se torne clicável dentro do tempo de espera.
     *
     * @param locators lista de localizadores CSS/XPath
     * @return elemento clicável ou {@code null} se nenhum estiver disponível
     */
    private WebElement findClickableElement(By... locators) {
        for (By locator : locators) {
            try {
                return wait.until(ExpectedConditions.elementToBeClickable(locator));
            } catch (Exception ignored) {
                // Elemento não disponível neste estado da página
            }
        }
        return null;
    }
}