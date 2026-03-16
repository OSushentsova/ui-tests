package ru.uitesting.pages;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.chrome.ChromeOptions;

public abstract class BasePage {

    static {
        // Настройки Selenide (выполняются один раз при загрузке класса)
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000; // 15 секунд (заменяет WebDriverWait)
        Configuration.pageLoadTimeout = 30000;
        Configuration.holdBrowserOpen = false;
        Configuration.screenshots = true;
        Configuration.savePageSource = false;

        // Настройки для обхода капчи (из предыдущих проектов)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        Configuration.browserCapabilities = options;

        // Отключаем автоматический вебдрайвер-менеджер, если нужна ручная настройка
        // Configuration.webdriverManager.enabled = false;
    }

    public BasePage() {
        // Конструктор без параметров - Selenide сам управляет драйвером
    }

    protected void open(String url) {
        Selenide.open(url);
    }

    protected String getCurrentUrl() {
        return WebDriverRunner.url();
    }

    protected String getPageTitle() {
        return Selenide.title();
    }

    protected void executeJavaScript(String script, Object... args) {
        Selenide.executeJavaScript(script, args);
    }

    protected void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}