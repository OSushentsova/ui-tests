package ru.uitesting.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchBlockPage extends BasePage {

    @FindBy(css = "input[placeholder='Откуда']")
    private WebElement fromInput;

    @FindBy(css = "input[placeholder='Куда']")
    private WebElement toInput;

    @FindBy(css = "input[placeholder='Туда']")
    private WebElement departureDateInput;

    @FindBy(css = "input[placeholder='Обратно']")
    private WebElement returnDateInput;

    public SearchBlockPage(WebDriver driver) {
        super(driver);
    }

    public boolean isFromFieldDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(fromInput)).isDisplayed();
    }

    public boolean isToFieldDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(toInput)).isDisplayed();
    }

    public boolean isDepartureDateFieldDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(departureDateInput)).isDisplayed();
    }

    public boolean isReturnDateFieldDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(returnDateInput)).isDisplayed();
    }

    public void enterFromCity(String city) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(fromInput));
        field.click();
        field.clear();
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        field.sendKeys(Keys.BACK_SPACE);
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = '';", field);
        field.sendKeys(city);

        wait.until(ExpectedConditions.elementToBeClickable(
                org.openqa.selenium.By.xpath("//div[contains(@class, 'suggestionName') and contains(text(), '" + city + "')]")
        )).click();
    }

    public void enterToCity(String city) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(toInput));
        field.click();
        field.clear();
        field.sendKeys(city);

        wait.until(ExpectedConditions.elementToBeClickable(
                org.openqa.selenium.By.xpath("//div[contains(@class, 'suggestionName') and contains(text(), '" + city + "')]")
        )).click();
    }

    public void clickSearchButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                org.openqa.selenium.By.xpath("//button//span[text()='Поиск']/..")
        ));
        button.click();
    }

    public boolean isDepartureDateHighlightedRed() {
        try {
            // Явно ждём до 3 секунд, пока не появится красный цвет
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));

            return shortWait.until(driver -> {
                WebElement parent = departureDateInput.findElement(org.openqa.selenium.By.xpath(".."));
                String parentBorderColor = parent.getCssValue("border-color");
                return parentBorderColor != null &&
                        (parentBorderColor.contains("213, 0, 98") ||
                                parentBorderColor.contains("213,0,98"));
            });

        } catch (Exception e) {
            return false;
        }
    }
}