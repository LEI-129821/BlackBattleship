package iscteiul.ista.blackbattleship.testsuite129837.pages;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.support.FindBy;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import iscteiul.ista.blackbattleship.testsuite129837.tests.UserStory7SelenideTest;

/**
 * Page Object Class da User Story 7 (versão Selenide, com Page Factory).
 * <p>
 * Representa a página inicial do jogo Battleship em
 * {@code https://papergames.io/en/battleship} e encapsula as operações
 * necessárias para o cenário completo da User Story 7: clicar em "Play online
 * with a random player", inserir o nickname no diálogo de registo de convidado
 * e clicar em "Continue". Todos os localizadores (CSS e/ou XPath) ficam
 * definidos exclusivamente nesta classe, de modo a que a classe de teste
 * ({@link UserStory7SelenideTest}) não dependa da estrutura do HTML.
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
 * @see UserStory7SelenideTest
 */
public class UserStory7Page {

    /** URL da página web sobre a qual o cenário de teste é executado. */
    public static final String URL = "https://papergames.io/en/battleship";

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
     * Botão "Play online with a random player". Localizador CSS registado pelo
     * Selenium IDE ({@code css:finder}). Alternativa XPath registada:
     * {@code //app-juicy-button[4]/button/span[2]}.
     */
    @FindBy(css = ".btn-secondary:nth-child(2)")
    private SelenideElement playRandomPlayerButton;

    /**
     * Campo de texto do nickname no diálogo de registo de convidado
     * ({@code app-guest-registration-dialog}). A classe {@code input-xl} é o
     * {@code css:finder} registado pelo Selenium IDE; alternativa XPath
     * registada: {@code //input[@type='text']}.
     */
    @FindBy(css = "app-guest-registration-dialog .input-xl")
    private SelenideElement nicknameInput;

    /**
     * Botão "Continue" do diálogo de registo de convidado. Localizador XPath
     * baseado no texto do botão (registado pelo Selenium IDE como
     * {@code xpath:innerText}), restringido ao diálogo. Alternativa CSS
     * registada: {@code .p-3 > .btn}.
     */
    @FindBy(xpath = "//app-guest-registration-dialog//button[contains(.,'Continue')]")
    private SelenideElement continueButton;

    /** Diálogo de registo de convidado (pede o nickname). Localizador CSS. */
    @FindBy(css = "app-guest-registration-dialog")
    private SelenideElement guestDialog;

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
     * Clica no botão "Play online with a random player", comportando-se como um
     * humano: espera que o botão esteja visível, desloca-o para a zona visível,
     * move o rato até ele, hesita um instante, clica e observa o resultado.
     */
    public void clickPlayOnlineWithRandomPlayer() {
        playRandomPlayerButton.shouldBe(visible, enabled).scrollIntoView("{block: 'center'}");
        humanPause(REACT_MIN_MS, REACT_MAX_MS);

        playRandomPlayerButton.hover();
        humanPause(300, 700);

        playRandomPlayerButton.click();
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
        nicknameInput.shouldBe(visible, enabled);
        humanPause(REACT_MIN_MS, REACT_MAX_MS);
        nicknameInput.click();
        nicknameInput.clear();
        for (char c : nickname.toCharArray()) {
            nicknameInput.sendKeys(String.valueOf(c));
            humanPause(KEY_MIN_MS, KEY_MAX_MS);
        }
        humanPause(REACT_MIN_MS, REACT_MAX_MS);
    }

    /**
     * Clica no botão "Continue" do diálogo de registo de convidado, depois de
     * uma breve hesitação, e observa o resultado.
     */
    public void clickContinue() {
        continueButton.shouldBe(visible, enabled).hover();
        humanPause(300, 700);
        continueButton.click();
        humanPause(OBSERVE_MIN_MS, OBSERVE_MAX_MS);
    }

    /**
     * Indica se o diálogo de registo de convidado (que pede o nickname) está
     * visível neste momento. Não espera: devolve o estado atual.
     *
     * @return {@code true} se o diálogo está presente e visível
     */
    public boolean isNicknameDialogDisplayed() {
        return guestDialog.exists() && guestDialog.isDisplayed();
    }

    /**
     * Aguarda que o diálogo de registo de convidado desapareça, o que indica
     * que o nickname foi aceite. Se não desaparecer dentro do tempo limite do
     * Selenide, é lançada uma exceção ({@link AssertionError}).
     */
    public void waitForNicknameDialogToClose() {
        guestDialog.should(disappear);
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
