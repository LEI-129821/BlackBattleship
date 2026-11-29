package iscteiul.ista.blackbattleship.testsuite129837.pages;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.support.FindBy;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import iscteiul.ista.blackbattleship.testsuite129837.tests.UserStory16SelenideTest;

/**
 * Page Object Class da User Story 16 (versão Selenide, com Page Factory).
 * <p>
 * Representa a página inicial do jogo Battleship em
 * {@code https://papergames.io/en/battleship} e encapsula as operações
 * necessárias para o cenário de criação de um torneio: clicar em "Create
 * tournament", preencher o nome, adicionar uma descrição e clicar em "Create
 * and share". Todos os localizadores (CSS e/ou XPath) ficam definidos
 * exclusivamente nesta classe, de modo a que a classe de teste
 * ({@link UserStory16SelenideTest}) não dependa da estrutura do HTML.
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
 * @see UserStory16SelenideTest
 */
public class UserStory16Page {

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
     * Botão/ligação "Create tournament". Localizador CSS registado pelo
     * Selenium IDE ({@code css:finder}). Alternativa XPath registada:
     * {@code //a/span[2]}.
     */
    @FindBy(css = ".position-relative > .front")
    private SelenideElement createTournamentButton;

    /**
     * Campo "Tournament name" (tem o id {@code tf-name}). Localizador CSS.
     * Alternativa XPath registada: {@code //input[@id='tf-name']}.
     */
    @FindBy(css = "#tf-name")
    private SelenideElement tournamentNameInput;

    /**
     * Botão "+ Add a description". Localizador XPath baseado no texto do botão
     * (registado pelo Selenium IDE como {@code xpath:innerText}). Alternativa
     * CSS registada: {@code .tf__field:nth-child(3) > .btn}.
     */
    @FindBy(xpath = "//button[contains(.,'+ Add a description')]")
    private SelenideElement addDescriptionButton;

    /**
     * Área de texto da descrição (tem o id {@code tf-desc}). Localizador CSS.
     * Alternativa XPath registada: {@code //textarea[@id='tf-desc']}.
     */
    @FindBy(css = "#tf-desc")
    private SelenideElement descriptionTextarea;

    /**
     * Botão "Create and share". Localizador XPath baseado no texto do botão
     * (registado pelo Selenium IDE como {@code xpath:innerText}). Alternativa
     * CSS registada: {@code .btn-secondary}.
     */
    @FindBy(xpath = "//button[contains(.,'Create and share')]")
    private SelenideElement createAndShareButton;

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
     * Clica em "Create tournament", como um humano: espera que o elemento
     * esteja visível, desloca-o para a zona visível, move o rato até ele,
     * hesita, clica e observa o resultado.
     */
    public void clickCreateTournament() {
        humanClick(createTournamentButton);
    }

    /**
     * Preenche o campo "Tournament name": clica no campo, limpa o seu conteúdo e
     * escreve o nome tecla a tecla.
     *
     * @param name o nome do torneio
     */
    public void enterTournamentName(String name) {
        typeLikeHuman(tournamentNameInput, name);
    }

    /**
     * Clica em "+ Add a description" para mostrar o campo da descrição.
     */
    public void clickAddDescription() {
        humanClick(addDescriptionButton);
    }

    /**
     * Preenche a descrição do torneio: clica na área de texto, limpa o seu
     * conteúdo e escreve a descrição tecla a tecla.
     *
     * @param description a descrição do torneio
     */
    public void enterDescription(String description) {
        typeLikeHuman(descriptionTextarea, description);
    }

    /**
     * Clica em "Create and share" para criar o torneio.
     */
    public void clickCreateAndShare() {
        humanClick(createAndShareButton);
    }

    /**
     * Devolve o texto atualmente escrito no campo "Tournament name".
     *
     * @return o valor do campo do nome do torneio
     */
    public String getTournamentNameValue() {
        return tournamentNameInput.shouldBe(visible).getValue();
    }

    /**
     * Devolve o texto atualmente escrito na área de texto da descrição.
     *
     * @return o valor do campo da descrição
     */
    public String getDescriptionValue() {
        return descriptionTextarea.shouldBe(visible).getValue();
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
     * Clica num elemento comportando-se como um humano: espera que esteja
     * visível e ativo, desloca-o para a zona visível, move o rato até ele,
     * hesita, clica e observa o resultado.
     *
     * @param element elemento a clicar
     */
    private void humanClick(SelenideElement element) {
        element.shouldBe(visible, enabled).scrollIntoView("{block: 'center'}");
        humanPause(REACT_MIN_MS, REACT_MAX_MS);

        element.hover();
        humanPause(300, 700);

        element.click();
        humanPause(OBSERVE_MIN_MS, OBSERVE_MAX_MS);
    }

    /**
     * Escreve texto num campo comportando-se como um humano: espera que o campo
     * esteja visível e ativo, clica nele, limpa-o e escreve o texto tecla a
     * tecla, com pequenas pausas entre teclas.
     *
     * @param field campo de texto
     * @param text  texto a escrever
     */
    private void typeLikeHuman(SelenideElement field, String text) {
        field.shouldBe(visible, enabled);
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
        Selenide.sleep(ThreadLocalRandom.current().nextInt(minMs, maxMs + 1));
    }
}
