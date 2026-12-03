package iscteiul.ista.blackbattleship;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object Class da User Story 7.
 * <p>
 * Representa a página inicial do jogo Battleship em
 * {@code https://papergames.io/en/battleship} e encapsula as operações
 * necessárias para o cenário completo da User Story 7: clicar em "Play online
 * with a random player", inserir o nickname no diálogo de registo de convidado
 * e clicar em "Continue".
 * Todos os localizadores (CSS e/ou XPath) ficam definidos exclusivamente nesta
 * classe, de modo a que a classe de teste ({@link UserStory7Test}) não dependa
 * da estrutura do HTML.
 * </p>
 * <p>
 * As operações incluem pausas aleatórias (ver {@link #humanPause(int, int)})
 * para que a execução se aproxime do ritmo de um utilizador humano a usar a
 * interface gráfica.
 * </p>
 *
 * @see UserStory7Test
 */
public class UserStory7 {

    /** URL da página web sobre a qual o cenário de teste é executado. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo (em segundos) de espera por elementos da página. */
    private static final int TIMEOUT_SECONDS = 10;

    /** Tempo máximo (em segundos) de espera pelo banner de consentimento. */
    private static final int CONSENT_TIMEOUT_SECONDS = 5;

    /** Pausa mínima (ms) de um humano a "ler" a página depois de ela carregar. */
    private static final int READ_PAGE_MIN_MS = 2500;

    /** Pausa máxima (ms) de um humano a "ler" a página depois de ela carregar. */
    private static final int READ_PAGE_MAX_MS = 4000;

    /** Pausa mínima (ms) entre localizar o elemento e clicar nele. */
    private static final int REACT_MIN_MS = 600;

    /** Pausa máxima (ms) entre localizar o elemento e clicar nele. */
    private static final int REACT_MAX_MS = 1400;

    /** Pausa mínima (ms) para observar o resultado de uma ação. */
    private static final int OBSERVE_MIN_MS = 1500;

    /** Pausa máxima (ms) para observar o resultado de uma ação. */
    private static final int OBSERVE_MAX_MS = 2500;

    /**
     * Localizador CSS do botão "Play online with a random player", tal como
     * registado pelo Selenium IDE ({@code css:finder}). Alternativa XPath
     * registada: {@code //app-juicy-button[4]/button/span[2]}.
     */
    private static final By PLAY_RANDOM_PLAYER_BUTTON =
            By.cssSelector(".btn-secondary:nth-child(2)");

    /**
     * Localizador CSS do campo de texto do nickname no diálogo de registo de
     * convidado ({@code app-guest-registration-dialog}). A classe
     * {@code input-xl} é o {@code css:finder} registado pelo Selenium IDE;
     * alternativa XPath registada: {@code //input[@type='text']}.
     */
    private static final By NICKNAME_INPUT =
            By.cssSelector("app-guest-registration-dialog .input-xl");

    /**
     * Localizador XPath do botão "Continue" do diálogo de registo de convidado
     * (baseado no texto do botão, registado pelo Selenium IDE como
     * {@code xpath:innerText}, restringido ao diálogo). Alternativa CSS
     * registada: {@code .p-3 > .btn}.
     */
    private static final By CONTINUE_BUTTON =
            By.xpath("//app-guest-registration-dialog//button[contains(.,'Continue')]");

    /** Localizador CSS do diálogo de registo de convidado (pede o nickname). */
    private static final By GUEST_DIALOG = By.cssSelector("app-guest-registration-dialog");

    /** Pausa mínima (ms) entre teclas ao escrever, para simular dactilografia humana. */
    private static final int KEY_MIN_MS = 70;

    /** Pausa máxima (ms) entre teclas ao escrever, para simular dactilografia humana. */
    private static final int KEY_MAX_MS = 190;

    /**
     * Localizador CSS do botão "Consent" do banner de cookies (Google Funding
     * Choices) que cobre a página quando é aberta pela primeira vez.
     */
    private static final By CONSENT_BUTTON = By.cssSelector("button.fc-cta-consent");

    /** Localizador CSS da camada que bloqueia os cliques enquanto o banner está visível. */
    private static final By CONSENT_OVERLAY = By.cssSelector(".fc-dialog-overlay");

    /** Instância do WebDriver usada para interagir com o browser. */
    private final WebDriver driver;

    /** Mecanismo de espera explícita utilizado nas interações. */
    private final WebDriverWait wait;

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instância do {@link WebDriver} já inicializada
     */
    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_SECONDS));
    }

    /**
     * Abre a página inicial do Battleship, aguarda que o documento fique
     * completamente carregado, aceita o banner de cookies (se aparecer) e faz
     * uma pausa a simular a leitura da página por um humano.
     */
    public void open() {
        driver.get(URL);
        wait.until(d -> "complete".equals(
                ((JavascriptExecutor) d).executeScript("return document.readyState")));
        acceptConsentIfPresent();
        humanPause(READ_PAGE_MIN_MS, READ_PAGE_MAX_MS);
    }

    /**
     * Aceita o banner de consentimento de cookies, caso apareça. O banner cobre
     * a página com uma camada transparente que impede cliques noutros
     * elementos ({@code ElementClickInterceptedException}), pelo que tem de ser
     * fechado antes de qualquer interação. Se o banner não surgir dentro do
     * tempo limite, o método termina sem erro.
     */
    public void acceptConsentIfPresent() {
        try {
            WebDriverWait consentWait =
                    new WebDriverWait(driver, Duration.ofSeconds(CONSENT_TIMEOUT_SECONDS));
            WebElement consent =
                    consentWait.until(ExpectedConditions.elementToBeClickable(CONSENT_BUTTON));
            humanPause(REACT_MIN_MS, REACT_MAX_MS);
            consent.click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(CONSENT_OVERLAY));
        } catch (TimeoutException e) {
            // Banner de consentimento não apareceu: nada a fazer.
        }
    }

    /**
     * Clica no botão "Play online with a random player", comportando-se como um
     * humano: espera que o botão esteja clicável, desloca-o para a zona visível,
     * move o rato até ele, hesita um instante, clica e observa o resultado.
     */
    public void clickPlayOnlineWithRandomPlayer() {
        WebElement button =
                wait.until(ExpectedConditions.elementToBeClickable(PLAY_RANDOM_PLAYER_BUTTON));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", button);
        humanPause(REACT_MIN_MS, REACT_MAX_MS);

        new Actions(driver).moveToElement(button).pause(Duration.ofMillis(
                ThreadLocalRandom.current().nextInt(300, 700))).perform();

        button.click();
        humanPause(OBSERVE_MIN_MS, OBSERVE_MAX_MS);
    }

    /**
     * Insere o nickname no campo de texto do diálogo de registo de convidado.
     * <p>
     * Espera que o campo esteja visível, clica nele, limpa qualquer conteúdo e
     * escreve o nickname tecla a tecla, com pequenas pausas entre teclas, como
     * faria um humano.
     * </p>
     *
     * @param nickname o nickname a inserir
     */
    public void typeNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(NICKNAME_INPUT));
        humanPause(REACT_MIN_MS, REACT_MAX_MS);
        input.click();
        input.clear();
        for (char c : nickname.toCharArray()) {
            input.sendKeys(String.valueOf(c));
            humanPause(KEY_MIN_MS, KEY_MAX_MS);
        }
        humanPause(REACT_MIN_MS, REACT_MAX_MS);
    }

    /**
     * Clica no botão "Continue" do diálogo de registo de convidado, depois de
     * uma breve hesitação, e observa o resultado.
     */
    public void clickContinue() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(CONTINUE_BUTTON));
        new Actions(driver).moveToElement(button).pause(Duration.ofMillis(
                ThreadLocalRandom.current().nextInt(300, 700))).perform();
        button.click();
        humanPause(OBSERVE_MIN_MS, OBSERVE_MAX_MS);
    }

    /**
     * Indica se o diálogo de registo de convidado (que pede o nickname) está
     * visível neste momento.
     *
     * @return {@code true} se o diálogo está presente e visível
     */
    public boolean isNicknameDialogDisplayed() {
        return !driver.findElements(GUEST_DIALOG).isEmpty()
                && driver.findElement(GUEST_DIALOG).isDisplayed();
    }

    /**
     * Aguarda que o diálogo de registo de convidado desapareça, o que indica
     * que o nickname foi aceite.
     *
     * @return {@code true} se o diálogo deixou de estar visível dentro do tempo
     *         limite; caso contrário é lançada uma
     *         {@link org.openqa.selenium.TimeoutException}
     */
    public boolean waitForNicknameDialogToClose() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(GUEST_DIALOG));
    }

    /**
     * Devolve o URL atual do separador ativo do browser.
     *
     * @return o URL da página atualmente carregada
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Faz uma pausa de duração aleatória no intervalo indicado, para simular o
     * tempo de reação de um utilizador humano.
     *
     * @param minMs duração mínima da pausa, em milissegundos
     * @param maxMs duração máxima da pausa, em milissegundos
     */
    public void humanPause(int minMs, int maxMs) {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(minMs, maxMs + 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
