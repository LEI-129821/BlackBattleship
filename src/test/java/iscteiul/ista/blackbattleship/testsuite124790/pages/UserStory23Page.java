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
 * Page Object da US23, que encapsula a navegação pelas secções de avatares e
 * emojis da loja.
 *
 * <p>Os localizadores são declarados através de {@link FindBy} e inicializados
 * pelo Page Factory Selenide através de {@link Selenide#page(Class)}.</p>
 */
public class UserStory23Page {

    /** Página inicial usada para aceder à loja. */
    public static final String HOME_URL = "https://papergames.io/en/battleship";
    public static final String SHOP_PATH = "/en/shop";
    public static final String AVATARS_PATH = "/en/shop/avatars";
    public static final String EMOJIS_PATH = "/en/shop/emojis";

    private static final int CONSENT_TIMEOUT_SECONDS = 10;

    @FindBy(xpath = "//a[contains(@href, '/en/shop') and not(contains(@href, '/en/shop/'))"
            + " and normalize-space(.)='Shop']")
    private SelenideElement shopLink;

    @FindBy(css = "a[href*='/en/shop/avatars']")
    private SelenideElement avatarsLink;

    @FindBy(css = "a[href*='/en/shop/emojis']")
    private SelenideElement emojisLink;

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

    /** Navega para a loja através da ligação da interface. */
    public void openShop() {
        click(shopLink);
        webdriver().shouldHave(urlContaining(SHOP_PATH));
        humanPause(900, 1500);
    }

    /** Abre a secção de avatares. */
    public void openAvatars() {
        click(avatarsLink);
        webdriver().shouldHave(urlContaining(AVATARS_PATH));
        humanPause(900, 1500);
    }

    /** Abre a secção de emojis. */
    public void openEmojis() {
        click(emojisLink);
        webdriver().shouldHave(urlContaining(EMOJIS_PATH));
        humanPause(900, 1500);
    }

    /**
     * Volta à loja usando a navegação do browser, para abrir outra secção.
     */
    public void returnToShop() {
        Selenide.back();
        webdriver().shouldHave(urlContaining(SHOP_PATH));
        humanPause(700, 1100);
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
