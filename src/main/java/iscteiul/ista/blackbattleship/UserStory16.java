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
 * Page Object Class da User Story 16.
 * <p>
 * Representa a página inicial do jogo Battleship em
 * {@code https://papergames.io/en/battleship} e encapsula as operações
 * necessárias para o cenário de criação de um torneio: clicar em "Create
 * tournament", preencher o nome, adicionar uma descrição e clicar em "Create
 * and share". Todos os localizadores (CSS e/ou XPath) ficam definidos
 * exclusivamente nesta classe, de modo a que a classe de teste
 * ({@link UserStory16Test}) não dependa da estrutura do HTML.
 * </p>
 * <p>
 * As operações incluem pausas aleatórias (ver {@link #humanPause(int, int)})
 * para que a execução se aproxime do ritmo de um utilizador humano a usar a
 * interface gráfica.
 * </p>
 *
 * @see UserStory16Test
 */
public class UserStory16 {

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

    /** Pausa mínima (ms) entre localizar o elemento e interagir com ele. */
    private static final int REACT_MIN_MS = 600;

    /** Pausa máxima (ms) entre localizar o elemento e interagir com ele. */
    private static final int REACT_MAX_MS = 1400;

    /** Pausa mínima (ms) para observar o resultado de uma ação. */
    private static final int OBSERVE_MIN_MS = 1500;

    /** Pausa máxima (ms) para observar o resultado de uma ação. */
    private static final int OBSERVE_MAX_MS = 2500;

    /** Pausa mínima (ms) entre teclas ao escrever, para simular dactilografia humana. */
    private static final int KEY_MIN_MS = 70;

    /** Pausa máxima (ms) entre teclas ao escrever, para simular dactilografia humana. */
    private static final int KEY_MAX_MS = 190;

    /**
     * Localizador CSS do botão/ligação "Create tournament", tal como registado
     * pelo Selenium IDE ({@code css:finder}). Alternativa XPath registada:
     * {@code //a/span[2]}.
     */
    private static final By CREATE_TOURNAMENT_BUTTON =
            By.cssSelector(".position-relative > .front");

    /**
     * Localizador CSS do campo "Tournament name" (o campo tem o id
     * {@code tf-name}). Alternativa XPath registada:
     * {@code //input[@id='tf-name']}.
     */
    private static final By TOURNAMENT_NAME_INPUT = By.cssSelector("#tf-name");

    /**
     * Localizador XPath do botão "+ Add a description" (baseado no texto do
     * botão, registado pelo Selenium IDE como {@code xpath:innerText}).
     * Alternativa CSS registada: {@code .tf__field:nth-child(3) > .btn}.
     */
    private static final By ADD_DESCRIPTION_BUTTON =
            By.xpath("//button[contains(.,'+ Add a description')]");

    /**
     * Localizador CSS da área de texto da descrição (o campo tem o id
     * {@code tf-desc}). Alternativa XPath registada:
     * {@code //textarea[@id='tf-desc']}.
     */
    private static final By DESCRIPTION_TEXTAREA = By.cssSelector("#tf-desc");

    /**
     * Localizador XPath do botão "Create and share" (baseado no texto do
     * botão, registado pelo Selenium IDE como {@code xpath:innerText}).
     * Alternativa CSS registada: {@code .btn-secondary}.
     */
    private static final By CREATE_AND_SHARE_BUTTON =
            By.xpath("//button[contains(.,'Create and share')]");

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
    public UserStory16(WebDriver driver) {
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
     * Clica em "Create tournament", como um humano: espera que o elemento esteja
     * clicável, desloca-o para a zona visível, move o rato até ele, hesita, clica
     * e observa o resultado.
     */
    public void clickCreateTournament() {
        humanClick(CREATE_TOURNAMENT_BUTTON);
    }

    /**
     * Preenche o campo "Tournament name": clica no campo, limpa o seu conteúdo e
     * escreve o nome tecla a tecla.
     *
     * @param name o nome do torneio
     */
    public void enterTournamentName(String name) {
        typeLikeHuman(TOURNAMENT_NAME_INPUT, name);
    }

    /**
     * Clica em "+ Add a description" para mostrar o campo da descrição.
     */
    public void clickAddDescription() {
        humanClick(ADD_DESCRIPTION_BUTTON);
    }

    /**
     * Preenche a descrição do torneio: clica na área de texto, limpa o seu
     * conteúdo e escreve a descrição tecla a tecla.
     *
     * @param description a descrição do torneio
     */
    public void enterDescription(String description) {
        typeLikeHuman(DESCRIPTION_TEXTAREA, description);
    }

    /**
     * Clica em "Create and share" para criar o torneio.
     */
    public void clickCreateAndShare() {
        humanClick(CREATE_AND_SHARE_BUTTON);
    }

    /**
     * Devolve o texto atualmente escrito no campo "Tournament name".
     *
     * @return o valor do campo do nome do torneio
     */
    public String getTournamentNameValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(TOURNAMENT_NAME_INPUT))
                .getAttribute("value");
    }

    /**
     * Devolve o texto atualmente escrito na área de texto da descrição.
     *
     * @return o valor do campo da descrição
     */
    public String getDescriptionValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(DESCRIPTION_TEXTAREA))
                .getAttribute("value");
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
     * Clica num elemento comportando-se como um humano: espera que esteja
     * clicável, desloca-o para a zona visível, move o rato até ele, hesita,
     * clica e observa o resultado.
     *
     * @param locator localizador do elemento a clicar
     */
    private void humanClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        humanPause(REACT_MIN_MS, REACT_MAX_MS);

        new Actions(driver).moveToElement(element).pause(Duration.ofMillis(
                ThreadLocalRandom.current().nextInt(300, 700))).perform();

        element.click();
        humanPause(OBSERVE_MIN_MS, OBSERVE_MAX_MS);
    }

    /**
     * Escreve texto num campo comportando-se como um humano: espera que o campo
     * esteja clicável, clica nele, limpa-o e escreve o texto tecla a tecla, com
     * pequenas pausas entre teclas.
     *
     * @param locator localizador do campo de texto
     * @param text    texto a escrever
     */
    private void typeLikeHuman(By locator, String text) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(locator));
        humanPause(REACT_MIN_MS, REACT_MAX_MS);
        field.click();
        field.clear();
        for (char c : text.toCharArray()) {
            field.sendKeys(String.valueOf(c));
            humanPause(KEY_MIN_MS, KEY_MAX_MS);
        }
        humanPause(REACT_MIN_MS, REACT_MAX_MS);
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
