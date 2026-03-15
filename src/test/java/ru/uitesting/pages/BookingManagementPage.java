package ru.uitesting.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.ArrayList;

public class BookingManagementPage extends BasePage {

    @FindBy(css = "input[placeholder='Номер бронирования или билета']")
    private WebElement bookingNumberInput;

    @FindBy(css = "input[placeholder='Фамилия клиента']")
    private WebElement lastNameInput;

    @FindBy(xpath = "//button[@type='submit']//span[text()='Поиск']/..")
    private WebElement searchButton;

    @FindBy(css = "a.common-warning__close")
    private WebElement cookieCloseButton;

    @FindBy(css = "input#searchOrderAgreeChb")
    private WebElement agreeCheckbox;

    @FindBy(css = "button.btn_search--order")
    private WebElement findOrderButton;

    @FindBy(css = "div.message_error")
    private WebElement errorMessage;

    public BookingManagementPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnBookingManagementPage() {
        return driver.getCurrentUrl().contains("/services/booking-management");
    }

    public boolean isBookingNumberFieldDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(bookingNumberInput)).isDisplayed();
    }

    public boolean isLastNameFieldDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(lastNameInput)).isDisplayed();
    }

    public boolean isSearchButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(searchButton)).isDisplayed();
    }

    public void enterBookingNumber(String number) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(bookingNumberInput));
        field.click();
        field.clear();
        field.sendKeys(number);
    }

    public void enterLastName(String lastName) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(lastNameInput));
        field.click();
        field.clear();
        field.sendKeys(lastName);
    }

    public void clickSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public void switchToNewTab() {
        wait.until(driver -> driver.getWindowHandles().size() > 1);
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
        wait.until(ExpectedConditions.presenceOfElementLocated(
                org.openqa.selenium.By.cssSelector("body")
        ));
    }

    public boolean isOnTicketPage(String bookingNumber, String lastName) {
        return driver.getCurrentUrl().contains("/search-order/" + bookingNumber + "/" + lastName);
    }

    public void closeCookieBanner() {
        try {
            WebElement banner = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            org.openqa.selenium.By.cssSelector("div.common-warning__inner")
                    )
            );

            WebElement closeButton = banner.findElement(
                    org.openqa.selenium.By.cssSelector("a.common-warning__close")
            );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", closeButton
            );

            Thread.sleep(500);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeButton);

            wait.until(ExpectedConditions.invisibilityOf(banner));

        } catch (Exception ignored) {
        }
    }

    public void clickAgreeCheckbox() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                org.openqa.selenium.By.cssSelector("div.common-warning__inner")
        ));

        WebElement checkbox = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        org.openqa.selenium.By.cssSelector("input#searchOrderAgreeChb")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", checkbox
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }

    public void clickFindOrderButton() {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(findOrderButton)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", button
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(errorMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessageText() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
        } catch (Exception e) {
            return "";
        }
    }
}