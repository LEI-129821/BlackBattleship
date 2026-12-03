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
import org.openqa.selenium.Keys;

/**
 * Page Object em Selenide para o cenário da User Story 13 (interagir com os
 * botões iniciais e disparar sobre uma célula alvo ".target" sem ser bloqueado
 * por overlays de cookies ou diálogos CDK).
 */
public class UserStory13Page {

    private static final String BASE_URL = "https://papergames.io/en/battleship";

    private final SelenideElement cookieOverlayCss = $(".fc-dialog-overlay");
    private final SelenideElement consentButtonXpath = $(
            byXpath("//button[contains(.,'Consent') or contains(.,'Accept') or contains(.,'Agree') or contains(@class,'fc-cta-consent')]")
    );
    private final SelenideElement cdkBackdropCss = $(".cdk-overlay-backdrop");
    private final SelenideElement firstButtonTouchCss = $(".w-100:nth-child(1) .mat-mdc-button-touch-target");
    private final SelenideElement firstButtonFrontCss = $(".w-100:nth-child(1) .front");
    private final SelenideElement firstButtonEdgeCss = $(".w-100:nth-child(1) .edge");
    private final SelenideElement secondButtonFrontCss = $(".w-100:nth-child(2) > .btn > .front");
    private final SelenideElement secondButtonTouchCss = $(".w-100:nth-child(2) > .btn .mat-mdc-button-touch-target");
    private final SelenideElement targetCellCss = $(".target");

    /**
     * Abre a página da Batalha Naval com as dimensões indicadas.
     *
     * @param width  largura em píxeis
     * @param height altura em píxeis
     * @return instância atual de {@link UserStory13Page}
     */
    public UserStory13Page openBattleship(int width, int height) {
        open(BASE_URL);
        WebDriverRunner.getWebDriver().manage().window().setSize(new Dimension(width, height));
        return this;
    }

    /**
     * Fecha ou contorna overlays ativos ({@code .fc-dialog-overlay} e
     * {@code .cdk-overlay-backdrop}) caso estejam a bloquear a interação.
     *
     * @return instância atual de {@link UserStory13Page}
     */
    public UserStory13Page dismissOverlaysIfPresent() {
        if (cookieOverlayCss.is(visible, Duration.ofSeconds(2))
                && consentButtonXpath.is(visible, Duration.ofSeconds(2))) {
            consentButtonXpath.click();
        }

        if (cdkBackdropCss.is(exist, Duration.ofSeconds(2))) {
            $("body").sendKeys(Keys.ESCAPE);
        }
        return this;
    }

    /**
     * Passa o cursor sobre os elementos do primeiro botão se não houver backdrop a bloquear.
     *
     * @return instância atual de {@link UserStory13Page}
     */
    public UserStory13Page hoverFirstButton() {
        dismissOverlaysIfPresent();
        if (!hasBlockingBackdrop()) {
            hoverIfVisible(firstButtonTouchCss);
            hoverIfVisible(firstButtonFrontCss);
            hoverIfVisible(firstButtonEdgeCss);
        }
        return this;
    }

    /**
     * Clica no segundo botão caso esteja visível e sem backdrop a intercetar.
     *
     * @return instância atual de {@link UserStory13Page}
     */
    public UserStory13Page clickSecondButtonIfAvailable() {
        dismissOverlaysIfPresent();
        if (!hasBlockingBackdrop() && secondButtonFrontCss.is(visible, Duration.ofSeconds(3))) {
            secondButtonFrontCss.click();
            hoverIfVisible(secondButtonTouchCss);
        }
        return this;
    }

    /**
     * Dispara sobre a célula alvo (".target") apenas se existir e não houver backdrop ativo.
     *
     * @return instância atual de {@link UserStory13Page}
     */
    public UserStory13Page shootTargetCellIfAvailable() {
        dismissOverlaysIfPresent();
        if (!hasBlockingBackdrop() && targetCellCss.is(visible, Duration.ofSeconds(3))) {
            targetCellCss.click();
        }
        return this;
    }

    /**
     * Valida que o browser permanece no domínio do Papergames.
     */
    public void verifyOnPapergamesDomain() {
        webdriver().shouldHave(urlContaining("papergames.io"), Duration.ofSeconds(5));
    }

    private boolean hasBlockingBackdrop() {
        return cookieOverlayCss.is(visible, Duration.ofMillis(400))
                || cdkBackdropCss.is(visible, Duration.ofMillis(400));
    }

    private void hoverIfVisible(SelenideElement element) {
        if (element.is(visible, Duration.ofSeconds(1))) {
            element.hover();
        }
    }
}