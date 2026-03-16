package ru.uitesting.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.util.Set;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class BookingManagementPage extends BasePage {

    private final SelenideElement bookingNumberInput = $("input[placeholder='Номер бронирования или билета']");
    private final SelenideElement lastNameInput = $("input[placeholder='Фамилия клиента']");
    private final SelenideElement searchButton = $(By.xpath("//button[@type='submit']//span[text()='Поиск']/.."));

    private final SelenideElement cookieBanner = $("div.common-warning__inner");
    private final SelenideElement agreeCheckbox = $("#searchOrderAgreeChb");
    private final SelenideElement findOrderButton = $("button.btn_search--order");
    private final SelenideElement errorMessage = $("div.message_error");

    public boolean isOnBookingManagementPage() {
        String currentUrl = Selenide.executeJavaScript("return window.location.href").toString();
        return currentUrl.contains("/services/booking-management");
    }

    public boolean isBookingNumberFieldDisplayed() {
        return bookingNumberInput.shouldBe(visible).isDisplayed();
    }

    public boolean isLastNameFieldDisplayed() {
        return lastNameInput.shouldBe(visible).isDisplayed();
    }

    public boolean isSearchButtonDisplayed() {
        return searchButton.shouldBe(visible).isDisplayed();
    }

    public void enterBookingNumber(String number) {
        bookingNumberInput.shouldBe(enabled, visible).click();
        bookingNumberInput.clear();
        bookingNumberInput.sendKeys(number);
    }

    public void enterLastName(String lastName) {
        lastNameInput.shouldBe(enabled, visible).click();
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);
    }

    public void clickSearchButton() {
        searchButton.shouldBe(enabled, visible).click();
    }

    public void switchToNewTab() {
        sleep(2000);
        Set<String> windowHandles = Selenide.webdriver().driver().getWebDriver().getWindowHandles();
        if (windowHandles.size() > 1) {
            String[] handles = windowHandles.toArray(new String[0]);
            Selenide.switchTo().window(handles[handles.length - 1]);
        }
        $("body").shouldBe(exist);
    }

    public boolean isOnTicketPage(String bookingNumber, String lastName) {
        String currentUrl = Selenide.executeJavaScript("return window.location.href").toString();
        return currentUrl.contains("/search-order/" + bookingNumber + "/" + lastName);
    }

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

    public void clickAgreeCheckbox() {
        sleep(1000);
        SelenideElement checkbox = agreeCheckbox.shouldBe(exist);
        checkbox.scrollIntoView("{block: 'center'}");
        if (!checkbox.isSelected()) {
            executeJavaScript("arguments[0].click();", checkbox);
        }
    }

    public void clickFindOrderButton() {
        findOrderButton.shouldBe(visible, enabled).click();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.shouldBe(visible).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessageText() {
        try {
            return errorMessage.shouldBe(visible).getText();
        } catch (Exception e) {
            return "";
        }
    }
}