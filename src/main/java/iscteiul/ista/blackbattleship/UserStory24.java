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
 * Page Object Class da User Story 24.
 * <p>
 * Representa a página inicial do jogo Battleship em
 * {@code https://papergames.io/en/battleship} e encapsula as operações
 * necessárias para o cenário "Cliquei em Gruppo - Pricing". Todos os
 * localizadores (CSS e/ou XPath) ficam definidos exclusivamente nesta classe,
 * de modo a que a classe de teste ({@link UserStory24Test}) não dependa da
 * estrutura do HTML.
 * </p>
 * <p>
 * As operações incluem pausas aleatórias (ver {@link #humanPause(int, int)})
 * para que a execução se aproxime do ritmo de um utilizador humano a usar a
 * interface gráfica.
 * </p>
 *
 * @see UserStory24Test
 */
public class UserStory24 {

    /** URL da página web sobre a qual o cenário de teste é executado. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Fragmento do URL da página de preços do Gruppo, para onde a ligação aponta. */
    public static final String PRICING_URL_FRAGMENT = "/en/pricing/gruppo";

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
     * Localizador XPath da ligação "Pricing" do Gruppo (baseado no atributo
     * {@code href}, registado pelo Selenium IDE como {@code xpath:href}).
     * Alternativa XPath registada: {@code //a[contains(.,'Pricing')]}.
     */
    private static final By PRICING_LINK =
            By.xpath("//a[contains(@href, '" + PRICING_URL_FRAGMENT + "')]");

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
    public UserStory24(WebDriver driver) {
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
     * Clica na ligação "Pricing" do Gruppo, comportando-se como um humano:
     * espera que a ligação esteja visível, desloca-a para a zona visível, move
     * o rato até ela, hesita um instante e clica.
     * <p>
     * Se a ligação abrir num novo separador, o controlo passa para esse
     * separador; se navegar no próprio separador, não é feita nenhuma troca.
     * Assim, as verificações seguintes ({@link #getCurrentUrl()},
     * {@link #waitForUrlContains(String)}) incidem sempre sobre a página de
     * destino.
     * </p>
     */
    public void clickPricing() {
        String originalWindow = driver.getWindowHandle();

        // A página pode ter mais do que uma ligação para a mesma página (por
        // exemplo, menu e rodapé): usar a primeira que esteja visível.
        WebElement link = wait.until(d -> d.findElements(PRICING_LINK).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(null));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", link);
        humanPause(REACT_MIN_MS, REACT_MAX_MS);

        new Actions(driver).moveToElement(link).pause(Duration.ofMillis(
                ThreadLocalRandom.current().nextInt(300, 700))).perform();

        link.click();

        // Esperar por um novo separador ou pela navegação no separador atual.
        wait.until(d -> d.getWindowHandles().size() > 1
                || d.getCurrentUrl().contains(PRICING_URL_FRAGMENT));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        humanPause(OBSERVE_MIN_MS, OBSERVE_MAX_MS);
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
     * Aguarda até que o URL atual contenha o fragmento indicado.
     *
     * @param fragment fragmento de texto esperado no URL
     * @return {@code true} se o URL passou a conter o fragmento dentro do tempo
     *         limite; caso contrário é lançada uma
     *         {@link org.openqa.selenium.TimeoutException}
     */
    public boolean waitForUrlContains(String fragment) {
        return wait.until(ExpectedConditions.urlContains(fragment));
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
