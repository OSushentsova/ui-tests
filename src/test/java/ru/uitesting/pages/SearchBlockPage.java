package ru.uitesting.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class SearchBlockPage extends BasePage {

    private final SelenideElement fromInput = $("input[placeholder='Откуда']");
    private final SelenideElement toInput = $("input[placeholder='Куда']");
    private final SelenideElement departureDateInput = $("input[placeholder='Туда']");
    private final SelenideElement returnDateInput = $("input[placeholder='Обратно']");

    @Step("Check if 'From' field is displayed")
    public boolean isFromFieldDisplayed() {
        return fromInput.shouldBe(visible).isDisplayed();
    }

    @Step("Check if 'To' field is displayed")
    public boolean isToFieldDisplayed() {
        return toInput.shouldBe(visible).isDisplayed();
    }

    @Step("Check if 'Departure date' field is displayed")
    public boolean isDepartureDateFieldDisplayed() {
        return departureDateInput.shouldBe(visible).isDisplayed();
    }

    @Step("Check if 'Return date' field is displayed")
    public boolean isReturnDateFieldDisplayed() {
        return returnDateInput.shouldBe(visible).isDisplayed();
    }

    @Step("Enter departure city: {city}")
    public void enterFromCity(String city) {
        fromInput.shouldBe(enabled, visible).click();
        fromInput.clear();
        fromInput.sendKeys(city);
        executeJavaScript("arguments[0].value = '';", fromInput);
        fromInput.sendKeys(city);

        $(By.xpath("//div[contains(@class, 'suggestionName') and contains(text(), '" + city + "')]"))
                .shouldBe(visible, enabled).click();
    }

    @Step("Enter destination city: {city}")
    public void enterToCity(String city) {
        toInput.shouldBe(enabled, visible).click();
        toInput.clear();
        toInput.sendKeys(city);

        $(By.xpath("//div[contains(@class, 'suggestionName') and contains(text(), '" + city + "')]"))
                .shouldBe(visible, enabled).click();
    }

    @Step("Click search button")
    public void clickSearchButton() {
        $(By.xpath("//button//span[text()='Поиск']/.."))
                .shouldBe(visible, enabled).click();
    }

    @Step("Check if departure date field is highlighted red")
    public boolean isDepartureDateHighlightedRed() {
        try {
            SelenideElement parent = departureDateInput.parent();
            parent.shouldBe(exist, visible);
            sleep(1000);
            String borderColor = parent.getCssValue("border-color");
            return borderColor != null &&
                    (borderColor.contains("213, 0, 98") || borderColor.contains("213,0,98"));
        } catch (Exception e) {
            return false;
        }
    }
}