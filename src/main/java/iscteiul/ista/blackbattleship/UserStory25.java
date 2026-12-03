package iscteiul.ista.blackbattleship;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para a User Story 25, que permite consultar a loja e os pacotes
 * de boosters.
 */
public class UserStory25 {

    private static final String HOME_URL = "https://papergames.io/en/battleship";
    private static final By COOKIE_CONSENT = By.cssSelector(
            "button.fc-cta-consent, button.fc-button.fc-cta-consent");
    private static final By COOKIE_OVERLAY = By.cssSelector(".fc-dialog-overlay");
    private static final By SHOP_LINK = By.xpath(
            "//a[contains(@href, '/en/shop') and not(contains(@href, '/en/shop/'))"
                    + " and normalize-space(.)='Shop']");
    private static final By BOOSTERS_LINK = By.cssSelector(
            "a[href*='/en/shop/boosters']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object associado à janela indicada.
     *
     * @param driver janela do browser utilizada pelo teste
     */
    public UserStory25(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página inicial e aceita o consentimento de cookies, se for
     * apresentado.
     */
    public void openHomePage() {
        driver.get(HOME_URL);
        wait.until(webDriver -> "complete".equals(
                ((JavascriptExecutor) webDriver).executeScript("return document.readyState")));
        acceptCookiesIfPresent();
        humanPause(700, 1200);
    }

    /**
     * Navega da página inicial para a loja.
     */
    public void openShop() {
        click(SHOP_LINK);
        wait.until(ExpectedConditions.urlContains("/en/shop"));
        humanPause(700, 1200);
    }

    /**
     * Abre a secção de pacotes de boosters.
     */
    public void openBoosters() {
        click(BOOSTERS_LINK);
        wait.until(ExpectedConditions.urlContains("/en/shop/boosters"));
        humanPause(800, 1400);
    }

    /**
     * Devolve o endereço atualmente aberto no browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    private void acceptCookiesIfPresent() {
        try {
            WebElement consent = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(COOKIE_CONSENT));
            click(consent);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(COOKIE_OVERLAY));
        } catch (org.openqa.selenium.TimeoutException ignored) {
            if (driver.findElements(COOKIE_OVERLAY).stream().anyMatch(WebElement::isDisplayed)) {
                throw ignored;
            }
        }
    }

    private void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        new Actions(driver)
                .moveToElement(element)
                .pause(Duration.ofMillis(randomDelay(250, 650)))
                .perform();
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void click(WebElement element) {
        element.click();
    }

    private void humanPause(int minimumMillis, int maximumMillis) {
        try {
            Thread.sleep(randomDelay(minimumMillis, maximumMillis));
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("A pausa de interação foi interrompida.", exception);
        }
    }

    private int randomDelay(int minimumMillis, int maximumMillis) {
        return ThreadLocalRandom.current().nextInt(minimumMillis, maximumMillis + 1);
    }
}
