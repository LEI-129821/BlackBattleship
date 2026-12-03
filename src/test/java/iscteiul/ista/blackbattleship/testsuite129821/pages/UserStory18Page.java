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
 * Page Object em Selenide para o cenário da User Story 18 (consultar os meus
 * torneios e interagir com os controlos associados no Papergames.io).
 */
public class UserStory18Page {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    private final SelenideElement appStoreImgXpath = $(byXpath("//img[@alt='Get it on the AppStore']"));
    private final SelenideElement firstActionButtonCss = $(".w-100:nth-child(1) .mat-mdc-button-touch-target");
    private final SelenideElement secondButtonFrontCss = $(".w-100:nth-child(2) > .btn > .front");
    private final SelenideElement secondButtonTextCss = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement relativeFrontCss = $(".position-relative > .front");
    private final SelenideElement myTournamentsXpath = $(byXpath("//span[contains(.,'My tournaments')]"));
    private final SelenideElement createTournamentXpath = $(byXpath("//a[contains(@href, '/en/t/create-tournament')]"));

    /**
     * Abre a página da Batalha Naval e ajusta as dimensões da janela.
     *
     * @param width  largura em píxeis
     * @param height altura em píxeis
     * @return instância atual de {@link UserStory18Page}
     */
    public UserStory18Page openBattleship(int width, int height) {
        open(BASE_URL);
        WebDriverRunner.getWebDriver().manage().window().setSize(new Dimension(width, height));
        return this;
    }

    /**
     * Executa ações de hover nos elementos visíveis da página.
     *
     * @return instância atual de {@link UserStory18Page}
     */
    public UserStory18Page hoverAvailableControls() {
        hoverIfVisible(appStoreImgXpath);
        hoverIfVisible(firstActionButtonCss);
        hoverIfVisible(secondButtonFrontCss);
        hoverIfVisible(secondButtonTextCss);
        hoverIfVisible(relativeFrontCss);
        return this;
    }

    /**
     * Seleciona "My tournaments" caso disponível e faz hover em "Create tournament".
     *
     * @return instância atual de {@link UserStory18Page}
     */
    public UserStory18Page openMyTournamentsIfAvailable() {
        if (myTournamentsXpath.is(visible, Duration.ofSeconds(3))) {
            myTournamentsXpath.click();
        }
        hoverIfVisible(createTournamentXpath);
        return this;
    }

    /**
     * Valida que o browser se mantém no domínio do Papergames.
     */
    public void verifyOnPapergamesDomain() {
        webdriver().shouldHave(urlContaining("papergames.io"), Duration.ofSeconds(5));
    }

    private void hoverIfVisible(SelenideElement element) {
        if (element.is(visible, Duration.ofSeconds(1))) {
            element.hover();
        }
    }
}
