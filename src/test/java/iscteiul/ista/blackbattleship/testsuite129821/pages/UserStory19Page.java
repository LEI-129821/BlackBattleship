package iscteiul.ista.blackbattleship.testsuite129821.pages;

import static com.codeborne.selenide.Condition.exist;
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
 * Page Object em Selenide para o cenário da User Story 19 (consultar o histórico
 * de partidas a partir da página da Batalha Naval no Papergames.io).
 */
public class UserStory19Page {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    private final SelenideElement historyLabelCss = $(".cdk-focused > .hide-if-collapsed");
    private final SelenideElement historyTextXpath = $(byXpath("//span[contains(.,'History')]"));
    private final SelenideElement historyLinkXpath = $(byXpath("//a[contains(@href, '/en/match-history')]"));

    /**
     * Abre a página da Batalha Naval e ajusta as dimensões da janela do browser.
     *
     * @param width  largura da janela em píxeis
     * @param height altura da janela em píxeis
     */
    public UserStory19Page openBattleship(int width, int height) {
        open(BASE_URL);
        WebDriverRunner.getWebDriver().manage().window().setSize(new Dimension(width, height));
        return this;
    }

    /**
     * Interage com a opção de histórico caso esteja disponível no estado atual da página.
     *
     * @return instância atual de {@link UserStory19Page}
     */
    public UserStory19Page navigateToHistoryIfAvailable() {
        if (historyTextXpath.is(visible, Duration.ofSeconds(3))) {
            historyTextXpath.click();
        } else if (historyLabelCss.is(visible, Duration.ofSeconds(2))) {
            historyLabelCss.click();
        }

        if (historyLinkXpath.is(exist, Duration.ofSeconds(2))) {
            historyLinkXpath.hover();
        }
        return this;
    }

    /**
     * Verifica que o browser permanece no domínio do Papergames.
     */
    public void verifyOnPapergamesDomain() {
        webdriver().shouldHave(urlContaining("papergames.io"), Duration.ofSeconds(5));
    }
}
