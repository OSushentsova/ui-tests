package ru.uitesting.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.Set;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class BookingManagementPage extends BasePage {

    private final SelenideElement bookingNumberInput = $("input[placeholder='Номер бронирования или билета']");
    private final SelenideElement lastNameInput = $("input[placeholder='Фамилия клиента']");
    private final SelenideElement searchButton = $(By.xpath("//button[@type='submit']//span[text()='Поиск']/.."));

    private final SelenideElement cookieBanner = $("div.common-warning__inner");
    private final SelenideElement agreeCheckbox = $("#searchOrderAgreeChb");
    private final SelenideElement findOrderButton = $("button.btn_search--order");
    private final SelenideElement errorMessage = $("div.message_error");

    @Step("Check if booking management page is opened")
    public boolean isOnBookingManagementPage() {
        return getCurrentUrl().contains("/services/booking-management");
    }

    @Step("Check if booking number field is displayed")
    public boolean isBookingNumberFieldDisplayed() {
        return bookingNumberInput.shouldBe(visible).isDisplayed();
    }

    @Step("Check if last name field is displayed")
    public boolean isLastNameFieldDisplayed() {
        return lastNameInput.shouldBe(visible).isDisplayed();
    }

    @Step("Check if search button is displayed")
    public boolean isSearchButtonDisplayed() {
        return searchButton.shouldBe(visible).isDisplayed();
    }

    @Step("Enter booking number: {number}")
    public void enterBookingNumber(String number) {
        bookingNumberInput.shouldBe(enabled, visible).click();
        bookingNumberInput.clear();
        bookingNumberInput.sendKeys(number);
    }

    @Step("Enter last name: {lastName}")
    public void enterLastName(String lastName) {
        lastNameInput.shouldBe(enabled, visible).click();
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);
    }

    @Step("Click search button on first page")
    public void clickSearchButton() {
        searchButton.shouldBe(enabled, visible).click();
    }

    @Step("Switch to newly opened tab")
    public void switchToNewTab() {
        sleep(2000);
        Set<String> windowHandles = Selenide.webdriver().driver().getWebDriver().getWindowHandles();
        if (windowHandles.size() > 1) {
            String[] handles = windowHandles.toArray(new String[0]);
            Selenide.switchTo().window(handles[handles.length - 1]);
        }
        $("body").shouldBe(exist);
    }

    @Step("Check if ticket page URL contains booking parameters")
    public boolean isOnTicketPage(String bookingNumber, String lastName) {
        return getCurrentUrl().contains("/search-order/" + bookingNumber + "/" + lastName);
    }

    @Step("Close cookie banner")
    public void closeCookieBanner() {
        try {
            cookieBanner.shouldBe(visible, exist);
            SelenideElement closeButton = cookieBanner.$("a.common-warning__close");
            if (closeButton.exists()) {
                executeJavaScript("arguments[0].click();", closeButton);
                cookieBanner.should(disappear);
            }
        } catch (Exception ignored) {}
    }

    @Step("Click agree checkbox")
    public void clickAgreeCheckbox() {
        sleep(1000);
        SelenideElement checkbox = agreeCheckbox.shouldBe(exist);
        checkbox.scrollIntoView("{block: 'center'}");
        if (!checkbox.isSelected()) {
            executeJavaScript("arguments[0].click();", checkbox);
        }
    }

    @Step("Click 'Find Order' button")
    public void clickFindOrderButton() {
        findOrderButton.shouldBe(visible, enabled).click();
    }

    @Step("Check if error message is displayed")
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.shouldBe(visible).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Get error message text")
    public String getErrorMessageText() {
        try {
            return errorMessage.shouldBe(visible).getText();
        } catch (Exception e) {
            return "";
        }
    }
}