package iscteiul.ista.blackbattleship.testsuite124790.pages;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.support.FindBy;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object da US05, que encapsula o acesso às políticas da comunidade.
 *
 * <p>Os localizadores são declarados nesta classe através de
 * {@link FindBy}. O Page Factory Selenide inicializa os elementos através de
 * {@link Selenide#page(Class)}.</p>
 */
public class UserStory5Page {

    /** Página inicial usada para aceder às ligações no rodapé. */
    public static final String HOME_URL = "https://papergames.io/en/battleship";

    public static final String PRIVACY_PATH = "/en/blog/privacy-policy";
    public static final String TERMS_PATH = "/en/blog/terms-conditions";
    public static final String MODERATION_PATH = "/en/blog/content-moderation-policy";

    private static final int CONSENT_TIMEOUT_SECONDS = 10;

    @FindBy(xpath = "//a[contains(@href, '/en/blog/privacy-policy')]")
    private SelenideElement privacyPolicyLink;

    @FindBy(xpath = "//a[contains(@href, '/en/blog/terms-conditions')]")
    private SelenideElement termsLink;

    @FindBy(xpath = "//a[contains(@href, '/en/blog/content-moderation-policy')]")
    private SelenideElement moderationPolicyLink;

    @FindBy(css = "button.fc-cta-consent, button.fc-button.fc-cta-consent")
    private SelenideElement consentButton;

    @FindBy(css = ".fc-dialog-overlay")
    private SelenideElement consentOverlay;

    /**
     * Abre a página inicial e fecha o consentimento de cookies, se estiver
     * presente.
     */
    public void openHomePage() {
        Selenide.open(HOME_URL);
        acceptConsentIfPresent();
        humanPause(1200, 2000);
    }

    /** Abre a política de privacidade. */
    public void openPrivacyPolicy() {
        openPolicy(privacyPolicyLink, PRIVACY_PATH);
    }

    /** Abre os termos e condições. */
    public void openTermsAndConditions() {
        openPolicy(termsLink, TERMS_PATH);
    }

    /** Abre a política de moderação de conteúdo. */
    public void openContentModerationPolicy() {
        openPolicy(moderationPolicyLink, MODERATION_PATH);
    }

    /**
     * Reabre a página inicial para começar a consulta de outra política num
     * estado de navegação limpo.
     */
    public void returnToHomePage() {
        openHomePage();
    }

    /**
     * Devolve o endereço da página atualmente aberta.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }

    private void openPolicy(SelenideElement link, String expectedPath) {
        click(link);
        webdriver().shouldHave(urlContaining(expectedPath));
        humanPause(900, 1500);
    }

    private void acceptConsentIfPresent() {
        try {
            consentButton.shouldBe(visible, Duration.ofSeconds(CONSENT_TIMEOUT_SECONDS));
        } catch (AssertionError exception) {
            if (consentOverlay.is(visible)) {
                throw exception;
            }
            return;
        }

        humanPause(500, 900);
        consentButton.shouldBe(enabled).click();
        consentOverlay.should(disappear, Duration.ofSeconds(CONSENT_TIMEOUT_SECONDS));
    }

    private void click(SelenideElement element) {
        element.shouldBe(visible, enabled).scrollIntoView("{block: 'center'}");
        humanPause(500, 900);
        element.hover();
        humanPause(300, 700);
        element.click();
    }

    private void humanPause(int minimumMillis, int maximumMillis) {
        Selenide.sleep(ThreadLocalRandom.current().nextInt(minimumMillis, maximumMillis + 1));
    }
}
