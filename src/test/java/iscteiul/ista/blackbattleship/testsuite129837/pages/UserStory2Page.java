package iscteiul.ista.blackbattleship.testsuite129837.pages;

import iscteiul.ista.blackbattleship.testsuite129837.tests.UserStory2SelenideTest;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.Selenide.webdriver;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.support.FindBy;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

/**
 * Page Object Class da User Story 2 (versão Selenide, com Page Factory).
 * <p>
 * Representa a página inicial do jogo Battleship em
 * {@code https://papergames.io/en/battleship} e encapsula as operações
 * necessárias para o cenário "Cliquei em Game guides". Todos os localizadores
 * (CSS e/ou XPath) ficam definidos exclusivamente nesta classe, de modo a que a
 * classe de teste ({@link UserStory2SelenideTest}) não dependa da estrutura do
 * HTML.
 * </p>
 * <p>
 * <b>Page Factory:</b> os elementos da página são declarados como campos
 * {@link SelenideElement} anotados com {@link FindBy}. A instância desta classe
 * é criada com {@link Selenide#page(Class)}, que inicializa esses campos. Os
 * elementos só são procurados na página quando são usados (inicialização
 * preguiçosa) e todas as ações do Selenide esperam automaticamente pelo
 * elemento.
 * </p>
 * <p>
 * As operações incluem pausas aleatórias (ver {@link #humanPause(int, int)})
 * para que a execução se aproxime do ritmo de um utilizador humano a usar a
 * interface gráfica.
 * </p>
 *
 * @see UserStory2SelenideTest
 */
public class UserStory2Page {

    /** URL da página web sobre a qual o cenário de teste é executado. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Fragmento do URL da página de destino da ligação "Game guides". */
    public static final String GAME_GUIDES_URL_FRAGMENT = "/docs/game-guides/";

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
     * Ligação "Game guides". Localizador XPath baseado no atributo
     * {@code href}, registado pelo Selenium IDE como {@code xpath:href}.
     */
    @FindBy(xpath = "//a[contains(@href, '/docs/game-guides/')]")
    private SelenideElement gameGuidesLink;

    /**
     * Botão "Consent" do banner de cookies (Google Funding Choices) que cobre a
     * página quando é aberta pela primeira vez. Localizador CSS.
     */
    @FindBy(css = "button.fc-cta-consent")
    private SelenideElement consentButton;

    /**
     * Camada que bloqueia os cliques enquanto o banner de cookies está
     * visível. Localizador CSS.
     */
    @FindBy(css = ".fc-dialog-overlay")
    private SelenideElement consentOverlay;

    /**
     * Abre a página inicial do Battleship, aceita o banner de cookies (se
     * aparecer) e faz uma pausa a simular a leitura da página por um humano.
     */
    public void open() {
        Selenide.open(URL);
        acceptConsentIfPresent();
        humanPause(READ_PAGE_MIN_MS, READ_PAGE_MAX_MS);
    }

    /**
     * Aceita o banner de consentimento de cookies, caso apareça. O banner cobre
     * a página com uma camada transparente que impede cliques noutros
     * elementos, pelo que tem de ser fechado antes de qualquer interação. Se o
     * banner não surgir dentro do tempo limite, o método termina sem erro.
     */
    public void acceptConsentIfPresent() {
        try {
            consentButton.shouldBe(visible, Duration.ofSeconds(CONSENT_TIMEOUT_SECONDS));
        } catch (AssertionError e) {
            return; // Banner de consentimento não apareceu: nada a fazer.
        }
        humanPause(REACT_MIN_MS, REACT_MAX_MS);
        consentButton.click();
        consentOverlay.should(disappear);
    }

    /**
     * Clica na ligação "Game guides", comportando-se como um humano: espera que
     * a ligação esteja visível, desloca-a para a zona visível, move o rato até
     * ela, hesita um instante, clica e observa o resultado.
     * <p>
     * A ligação tem {@code target="_blank"}, ou seja, abre num novo separador.
     * Por isso, após o clique o controlo passa para esse novo separador, para
     * que as verificações seguintes ({@link #getCurrentUrl()},
     * {@link #waitForUrlContaining(String)}) incidam sobre a página de destino.
     * </p>
     */
    public void clickGameGuides() {
        gameGuidesLink.shouldBe(visible).scrollIntoView("{block: 'center'}");
        humanPause(REACT_MIN_MS, REACT_MAX_MS);

        gameGuidesLink.hover();
        humanPause(300, 700);

        gameGuidesLink.click();

        // A ligação abre num novo separador: mudar para ele (o Selenide espera por ele).
        Selenide.switchTo().window(1);
        humanPause(OBSERVE_MIN_MS, OBSERVE_MAX_MS);
    }

    /**
     * Devolve o URL atual do separador ativo do browser.
     *
     * @return o URL da página atualmente carregada
     */
    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }

    /**
     * Aguarda até que o URL atual contenha o fragmento indicado. Se isso não
     * acontecer dentro do tempo limite do Selenide, é lançada uma exceção
     * ({@link AssertionError}).
     *
     * @param fragment fragmento de texto esperado no URL
     */
    public void waitForUrlContaining(String fragment) {
        webdriver().shouldHave(urlContaining(fragment));
    }

    /**
     * Faz uma pausa de duração aleatória no intervalo indicado, para simular o
     * tempo de reação de um utilizador humano.
     *
     * @param minMs duração mínima da pausa, em milissegundos
     * @param maxMs duração máxima da pausa, em milissegundos
     */
    public void humanPause(int minMs, int maxMs) {
        Selenide.sleep(ThreadLocalRandom.current().nextInt(minMs, maxMs + 1));
    }
}
