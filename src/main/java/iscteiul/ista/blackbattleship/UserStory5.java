package iscteiul.ista.blackbattleship;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object para a User Story 05, que permite consultar as políticas e
 * condições da comunidade.
 */
public class UserStory5 {

    private static final String HOME_URL = "https://papergames.io/en/battleship";
    private static final By COOKIE_CONSENT = By.cssSelector(
            "button.fc-cta-consent, button.fc-button.fc-cta-consent");
    private static final By COOKIE_OVERLAY = By.cssSelector(".fc-dialog-overlay");
    private static final By PRIVACY_POLICY_LINK = By.xpath(
            "//a[contains(@href, '/en/blog/privacy-policy')]");
    private static final By TERMS_LINK = By.xpath(
            "//a[contains(@href, '/en/blog/terms-conditions')]");
    private static final By MODERATION_POLICY_LINK = By.xpath(
            "//a[contains(@href, '/en/blog/content-moderation-policy')]");

    private final WebDriver driver;
    private final WebDriverWait wait;
    private String homeWindowHandle;

    /**
     * Cria o Page Object associado à janela indicada.
     *
     * @param driver janela do browser utilizada pelo teste
     */
    public UserStory5(WebDriver driver) {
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
        homeWindowHandle = driver.getWindowHandle();
        acceptCookiesIfPresent();
        humanPause(700, 1200);
    }

    /**
     * Abre a política de privacidade.
     */
    public void openPrivacyPolicy() {
        openPolicy(PRIVACY_POLICY_LINK, "/en/blog/privacy-policy");
    }

    /**
     * Abre os termos e condições.
     */
    public void openTermsAndConditions() {
        openPolicy(TERMS_LINK, "/en/blog/terms-conditions");
    }

    /**
     * Abre a política de moderação de conteúdo.
     */
    public void openContentModerationPolicy() {
        openPolicy(MODERATION_POLICY_LINK, "/en/blog/content-moderation-policy");
    }

    /**
     * Volta à página inicial para permitir consultar outra política.
     */
    public void returnToHomePage() {
        if (!driver.getWindowHandle().equals(homeWindowHandle)) {
            driver.close();
            driver.switchTo().window(homeWindowHandle);
        }
        driver.get(HOME_URL);
        wait.until(ExpectedConditions.urlContains("/en/battleship"));
        humanPause(600, 1000);
    }

    /**
     * Devolve o endereço atualmente aberto no browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    private void openPolicy(By locator, String expectedPath) {
        Set<String> existingWindows = new HashSet<>(driver.getWindowHandles());
        click(locator);
        wait.until(webDriver -> webDriver.getWindowHandles().size() > existingWindows.size()
                || webDriver.getCurrentUrl().contains(expectedPath));
        for (String windowHandle : driver.getWindowHandles()) {
            if (!existingWindows.contains(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        wait.until(ExpectedConditions.urlContains(expectedPath));
        humanPause(800, 1400);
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
