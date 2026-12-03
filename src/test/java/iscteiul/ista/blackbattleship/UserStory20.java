package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para o cenário da User Story 20 (aceder à lista de amigos
 * a partir da página da Batalha Naval no Papergames.io).
 */
public class UserStory20 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Localizador XPath para a ligação de amigos. */
    private final By friendsLinkXpath = By.xpath("//a[contains(@href, '/en/friends') or contains(.,'Friends')]");

    /** Localizador CSS para elementos focados ou ligados a amigos. */
    private final By friendsCss = By.cssSelector("a[href*='/en/friends'], .cdk-focused");

    /**
     * Construtor da classe {@code UserStory20}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory20(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    /**
     * Abre a página da Batalha Naval e define as dimensões da janela.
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
     * Clica na opção "Friends" caso esteja visível e clicável.
     *
     * @return {@code true} se o clique foi efetuado, {@code false} caso contrário
     */
    public boolean clickFriendsIfAvailable() {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(friendsLinkXpath));
            element.click();
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    /**
     * Verifica se existem elementos correspondentes ao localizador CSS no DOM.
     *
     * @return {@code true} se existirem elementos, {@code false} caso contrário
     */
    public boolean hasFriendsElements() {
        return !driver.findElements(friendsCss).isEmpty();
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
     * Executa o fluxo da User Story 20 de forma segura.
     */
    public void executeFriendsNavigationFlow() {
        openBattleshipWithSize(1264, 691);
        clickFriendsIfAvailable();
    }
}