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
 * Page Object para o cenário da User Story 18 (navegar e interagir com elementos
 * relacionados com torneios na página da Batalha Naval no Papergames.io).
 */
public class UserStory18 {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;

    /** Localizador XPath para a imagem da AppStore. */
    private final By appStoreImgXpath = By.xpath("//img[@alt='Get it on the AppStore']");

    /** Localizador CSS para a área de toque do primeiro botão. */
    private final By firstButtonTouchCss = By.cssSelector(".w-100:nth-child(1) .mat-mdc-button-touch-target");

    /** Localizador CSS para a face frontal do segundo botão. */
    private final By secondButtonFrontCss = By.cssSelector(".w-100:nth-child(2) > .btn > .front");

    /** Localizador CSS para o texto flexível do segundo botão. */
    private final By secondButtonTextCss = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    /** Localizador CSS para o elemento frontal com posicionamento relativo. */
    private final By relativeFrontCss = By.cssSelector(".position-relative > .front");

    /** Localizador XPath para a opção "My tournaments". */
    private final By myTournamentsXpath = By.xpath("//span[contains(.,'My tournaments')]");

    /** Localizador XPath para a ligação "Create tournament". */
    private final By createTournamentXpath = By.xpath("//a[contains(@href, '/en/t/create-tournament')]");

    /**
     * Construtor da classe {@code UserStory18}.
     *
     * @param driver instância ativa do {@link WebDriver}
     */
    public UserStory18(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.actions = new Actions(driver);
    }

    /**
     * Abre a página da Batalha Naval e ajusta o tamanho da janela.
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
     * Executa interações de hover sobre os controlos da página caso estejam presentes.
     */
    public void hoverPageElementsIfPresent() {
        hoverIfPresent(appStoreImgXpath);
        hoverIfPresent(firstButtonTouchCss);
        hoverIfPresent(secondButtonFrontCss);
        hoverIfPresent(secondButtonTextCss);
        hoverIfPresent(relativeFrontCss);
    }

    /**
     * Clica na opção "My tournaments" se estiver clicável e faz hover em "Create tournament".
     */
    public void interactWithTournamentsMenuIfPresent() {
        try {
            WebElement myTournaments = wait.until(ExpectedConditions.elementToBeClickable(myTournamentsXpath));
            myTournaments.click();
        } catch (Exception ignored) {
            // Opção não disponível neste estado da sessão/página
        }
        hoverIfPresent(createTournamentXpath);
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
     * Faz {@code moveToElement} sobre o primeiro elemento encontrado para o localizador.
     *
     * @param locator localizador CSS ou XPath
     */
    private void hoverIfPresent(By locator) {
        if (!driver.findElements(locator).isEmpty()) {
            WebElement el = driver.findElements(locator).get(0);
            if (el.isDisplayed()) {
                actions.moveToElement(el).perform();
            }
        }
    }

    /**
     * Executa o fluxo da User Story 18 de forma segura.
     */
    public void executeMyTournamentsFlow() {
        openBattleshipWithSize(1264, 691);
        hoverPageElementsIfPresent();
        interactWithTournamentsMenuIfPresent();
    }
}