package ru.uitesting.pages;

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
}