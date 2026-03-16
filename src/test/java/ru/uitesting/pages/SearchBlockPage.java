package ru.uitesting.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class SearchBlockPage extends BasePage {

    private final SelenideElement fromInput = $("input[placeholder='Откуда']");
    private final SelenideElement toInput = $("input[placeholder='Куда']");
    private final SelenideElement departureDateInput = $("input[placeholder='Туда']");
    private final SelenideElement returnDateInput = $("input[placeholder='Обратно']");

    public boolean isFromFieldDisplayed() {
        return fromInput.shouldBe(visible).isDisplayed();
    }

    public boolean isToFieldDisplayed() {
        return toInput.shouldBe(visible).isDisplayed();
    }

    public boolean isDepartureDateFieldDisplayed() {
        return departureDateInput.shouldBe(visible).isDisplayed();
    }

    public boolean isReturnDateFieldDisplayed() {
        return returnDateInput.shouldBe(visible).isDisplayed();
    }

    public void enterFromCity(String city) {
        fromInput.shouldBe(enabled, visible).click();
        fromInput.clear();
        fromInput.sendKeys(city);
        executeJavaScript("arguments[0].value = '';", fromInput);
        fromInput.sendKeys(city);

        $(By.xpath("//div[contains(@class, 'suggestionName') and contains(text(), '" + city + "')]"))
                .shouldBe(visible, enabled).click();
    }

    public void enterToCity(String city) {
        toInput.shouldBe(enabled, visible).click();
        toInput.clear();
        toInput.sendKeys(city);

        $(By.xpath("//div[contains(@class, 'suggestionName') and contains(text(), '" + city + "')]"))
                .shouldBe(visible, enabled).click();
    }

    public void clickSearchButton() {
        $(By.xpath("//button//span[text()='Поиск']/.."))
                .shouldBe(visible, enabled).click();
    }

    public boolean isDepartureDateHighlightedRed() {
        try {
            SelenideElement parent = departureDateInput.parent();

            parent.shouldBe(exist, visible);

            sleep(1000);

            String borderColor = parent.getCssValue("border-color");
            System.out.println("Parent border color: " + borderColor); // временно для диагностики

            return borderColor != null &&
                    (borderColor.contains("213, 0, 98") || borderColor.contains("213,0,98"));

        } catch (Exception e) {
            return false;
        }
    }
}