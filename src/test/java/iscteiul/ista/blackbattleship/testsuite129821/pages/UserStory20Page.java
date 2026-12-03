package iscteiul.ista.blackbattleship.testsuite129821.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import java.time.Duration;
import org.openqa.selenium.Dimension;

/**
 * Page Object em Selenide para o cenário da User Story 20 (aceder à lista de
 * amigos a partir da página da Batalha Naval no Papergames.io).
 */
public class UserStory20Page {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    private final SelenideElement friendsLinkXpath = $(
            byXpath("//a[contains(@href, '/en/friends') or contains(.,'Friends')]")
    );
    private final SelenideElement friendsCss = $("a[href*='/en/friends'], .cdk-focused");

    /**
     * Abre a página da Batalha Naval e define o tamanho da janela.
     *
     * @param width  largura em píxeis
     * @param height altura em píxeis
     * @return instância atual de {@link UserStory20Page}
     */
    public UserStory20Page openBattleship(int width, int height) {
        open(BASE_URL);
        WebDriverRunner.getWebDriver().manage().window().setSize(new Dimension(width, height));
        return this;
    }

    /**
     * Clica na ligação de amigos caso esteja visível.
     *
     * @return instância atual de {@link UserStory20Page}
     */
    public UserStory20Page openFriendsIfAvailable() {
        if (friendsLinkXpath.is(visible, Duration.ofSeconds(3))) {
            friendsLinkXpath.click();
        } else if (friendsCss.is(visible, Duration.ofSeconds(2))) {
            friendsCss.click();
        }
        return this;
    }

    /**
     * Valida que o URL atual pertence ao domínio do Papergames.
     */
    public void verifyOnPapergamesDomain() {
        webdriver().shouldHave(urlContaining("papergames.io"), Duration.ofSeconds(5));
    }
}