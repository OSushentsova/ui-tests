package ru.uitesting.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.stream.Collectors;

public class InfoMenuPage extends BasePage {

    // Константы с ожидаемыми заголовками
    private static final List<String> EXPECTED_TITLES = List.of(
            "Подготовка к полёту",
            "Полезная информация",
            "О компании"
    );

    // XPath для поиска всех заголовков
    private static final String TITLES_XPATH = EXPECTED_TITLES.stream()
            .map(title -> "//*[contains(text(), '" + title + "')]")
            .collect(Collectors.joining(" | "));

    public InfoMenuPage(WebDriver driver) {
        super(driver);
    }

    public boolean isExpandedAreaDisplayed() {
        try {
            return wait.until(driver1 ->
                    !driver1.findElements(By.xpath(TITLES_XPATH)).isEmpty()
            );
        } catch (Exception e) {
            return false;
        }
    }

    public List<String> getSectionTitles() {
        return driver.findElements(By.xpath(TITLES_XPATH)).stream()
                .map(el -> el.getText().trim())
                .filter(text -> !text.isEmpty())
                .distinct()
                .collect(Collectors.toList());
    }

    public boolean hasAllRequiredTitles() {
        List<String> foundTitles = getSectionTitles();
        return EXPECTED_TITLES.stream()
                .allMatch(expected ->
                        foundTitles.stream().anyMatch(found -> found.contains(expected))
                );
    }
}