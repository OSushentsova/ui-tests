package ru.uitesting.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class InfoMenuPage extends BasePage {

    private static final List<String> EXPECTED_TITLES = List.of(
            "Подготовка к полёту",
            "Полезная информация",
            "О компании"
    );

    public boolean isExpandedAreaDisplayed() {
        return EXPECTED_TITLES.stream()
                .anyMatch(title -> $(By.xpath("//*[contains(text(), '" + title + "')]")).isDisplayed());
    }

    public List<String> getSectionTitles() {
        return EXPECTED_TITLES.stream()
                .map(title -> $(By.xpath("//*[contains(text(), '" + title + "')]")).getText().trim())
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