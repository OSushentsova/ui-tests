package ru.uitesting.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Selenide.*;

public class InfoMenuPage extends BasePage {

    private static final List<String> EXPECTED_TITLES = List.of(
            "Подготовка к полёту",
            "Полезная информация",
            "О компании"
    );

    @Step("Check if dropdown menu is displayed")
    public boolean isExpandedAreaDisplayed() {
        return EXPECTED_TITLES.stream()
                .anyMatch(title -> $(By.xpath("//*[contains(text(), '" + title + "')]")).isDisplayed());
    }

    @Step("Get list of section titles")
    public List<String> getSectionTitles() {
        return EXPECTED_TITLES.stream()
                .map(title -> $(By.xpath("//*[contains(text(), '" + title + "')]")).getText().trim())
                .filter(text -> !text.isEmpty())
                .distinct()
                .collect(Collectors.toList());
    }

    @Step("Check if all three sections are present in menu")
    public boolean hasAllRequiredTitles() {
        List<String> foundTitles = getSectionTitles();
        return EXPECTED_TITLES.stream()
                .allMatch(expected ->
                        foundTitles.stream().anyMatch(found -> found.contains(expected))
                );
    }
}