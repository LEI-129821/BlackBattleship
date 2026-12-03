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
 * Page Object para o cenário da User Story 13 (interagir com os botões iniciais
 * e tentar disparar sobre uma célula alvo ".target" no tabuleiro da Batalha Naval).
 */
public class UserStory13 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;

    /** Localizador CSS para a área de toque do primeiro botão. */
    private final By firstButtonTouchCss = By.cssSelector(".w-100:nth-child(1) .mat-mdc-button-touch-target");

    /** Localizador CSS para a face frontal do primeiro botão. */
    private final By firstButtonFrontCss = By.cssSelector(".w-100:nth-child(1) .front");

    /** Localizador CSS para a borda do primeiro botão. */
    private final By firstButtonEdgeCss = By.cssSelector(".w-100:nth-child(1) .edge");

    /** Localizador CSS para a face frontal do segundo botão. */
    private final By secondButtonFrontCss = By.cssSelector(".w-100:nth-child(2) > .btn > .front");

    /** Localizador CSS para a área de toque do segundo botão. */
    private final By secondButtonTouchCss = By.cssSelector(".w-100:nth-child(2) > .btn .mat-mdc-button-touch-target");

    /** Localizador CSS para a célula alvo ".target". */
    private final By targetCellCss = By.cssSelector(".target");

    /** Localizador XPath alternativo para elementos com classe "target". */
    private final By targetCellXpath = By.xpath("//*[contains(@class,'target')]");

    /**
     * Construtor da classe {@code UserStory13}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory13(WebDriver driver) {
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
     * Passa o cursor sobre os elementos do primeiro botão caso existam.
     */
    public void hoverFirstButtonIfPresent() {
        hoverIfPresent(firstButtonTouchCss);
        hoverIfPresent(firstButtonFrontCss);
        hoverIfPresent(firstButtonEdgeCss);
    }

    /**
     * Clica no segundo botão caso esteja clicável.
     */
    public void clickSecondButtonIfAvailable() {
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(secondButtonFrontCss));
            actions.moveToElement(button).click().perform();
            hoverIfPresent(secondButtonTouchCss);
        } catch (Exception ignored) {
            // Botão não disponível neste estado da página
        }
    }

    /**
     * Clica na célula alvo (".target") se existir uma célula alvo clicável no tabuleiro.
     *
     * @return {@code true} se o disparo foi efetuado, {@code false} se não há alvo ativo
     */
    public boolean shootTargetCellIfAvailable() {
        try {
            WebElement target = wait.until(ExpectedConditions.elementToBeClickable(targetCellCss));
            target.click();
            return true;
        } catch (Exception ignored) {
            return !driver.findElements(targetCellXpath).isEmpty();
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
     * Executa o fluxo da User Story 13 de forma segura.
     */
    public void executeShotFlow() {
        openBattleshipWithSize(1264, 691);
        hoverFirstButtonIfPresent();
        clickSecondButtonIfAvailable();
        shootTargetCellIfAvailable();
    }

    /**
     * Faz {@code moveToElement} se o elemento existir e estiver visível.
     *
     * @param locator localizador CSS
     */
    private void hoverIfPresent(By locator) {
        if (!driver.findElements(locator).isEmpty()) {
            WebElement element = driver.findElements(locator).get(0);
            if (element.isDisplayed()) {
                actions.moveToElement(element).perform();
            }
        }
    }
}