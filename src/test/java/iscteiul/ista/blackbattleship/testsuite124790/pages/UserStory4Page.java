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
 * Page Object da US04, que encapsula a navegação até ao changelog.
 *
 * <p>Os localizadores pertencem exclusivamente a esta classe. Os campos
 * {@link SelenideElement} anotados com {@link FindBy} são inicializados pelo
 * Page Factory Selenide através de {@link Selenide#page(Class)}.</p>
 */
public class UserStory4Page {

    /** Página inicial usada para aceder à navegação da plataforma. */
    public static final String HOME_URL = "https://papergames.io/en/battleship";

    /** Fragmento esperado no endereço do changelog. */
    public static final String CHANGELOG_PATH = "/en/changelog";

    private static final int CONSENT_TIMEOUT_SECONDS = 10;

    @FindBy(xpath = "//a[contains(@href, '/en/changelog')]")
    private SelenideElement changelogLink;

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

    /**
     * Abre a página de novidades e aguarda o URL de destino.
     */
    public void openChangelog() {
        click(changelogLink);
        webdriver().shouldHave(urlContaining(CHANGELOG_PATH));
        humanPause(900, 1500);
    }

    /**
     * Devolve o endereço da página atualmente aberta.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return WebDriverRunner.url();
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
