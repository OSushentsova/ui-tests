package ru.uitesting.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    @FindBy(css = "[class*='logo'], img[alt*='Победа']")
    private WebElement logo;

    @FindBy(xpath = "//*[contains(text(), 'Информация')]")
    private WebElement infoMenuItem;

    @FindBy(css = ".dp-1e3lq48-root-card")
    private WebElement searchBlock;

    @FindBy(css = "button[data-testid='ads-popup-close-icon']")
    private WebElement closeAdsBannerButton;

    @FindBy(css = "button[data-testid='policy-popup-close-icon']")
    private WebElement closeCookieBannerButton;

    @FindBy(css = "footer")
    private WebElement footer;

    @FindBy(css = "a[href='/services/booking-management']")
    private WebElement bookingManagementLink;

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://flypobeda.ru/");
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isLogoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(logo)).isDisplayed();
    }

    public InfoMenuPage hoverOverInfoMenu() {
        wait.until(ExpectedConditions.visibilityOf(infoMenuItem));
        new Actions(driver).moveToElement(infoMenuItem).perform();
        return new InfoMenuPage(driver);
    }

    public void closeAllBanners() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeAdsBannerButton)).click();
        } catch (Exception ignored) {}

        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeCookieBannerButton)).click();
        } catch (Exception ignored) {}
    }

    public SearchBlockPage scrollToSearchBlock() {
        wait.until(ExpectedConditions.presenceOfElementLocated(
                org.openqa.selenium.By.cssSelector(".dp-1e3lq48-root-card")
        ));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", searchBlock
        );

        wait.until(ExpectedConditions.presenceOfElementLocated(
                org.openqa.selenium.By.cssSelector("input[placeholder='Откуда']")
        ));

        return new SearchBlockPage(driver);
    }

    public BookingManagementPage clickBookingManagementInFooter() {
        wait.until(ExpectedConditions.presenceOfElementLocated(
                org.openqa.selenium.By.cssSelector("footer")
        ));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'end', behavior: 'smooth'});",
                footer
        );

        WebElement bookingLink = wait.until(
                ExpectedConditions.elementToBeClickable(bookingManagementLink)
        );

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        bookingLink.click();

        return new BookingManagementPage(driver);
    }
}