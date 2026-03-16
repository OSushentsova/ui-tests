package ru.uitesting.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;

public class MainPage extends BasePage {

    private final SelenideElement logo = $("[class*='logo'], img[alt*='Победа']");
    private final SelenideElement infoMenuItem = $(byText("Информация"));
    private final SelenideElement searchBlock = $(".dp-1e3lq48-root-card");
    private final SelenideElement closeAdsBannerButton = $("button[data-testid='ads-popup-close-icon']");
    private final SelenideElement closeCookieBannerButton = $("button[data-testid='policy-popup-close-icon']");
    private final SelenideElement footer = $("footer");
    private final SelenideElement bookingManagementLink = $("a[href='/services/booking-management']");

    @Step("Open main page")
    public void open() {
        Selenide.open("https://flypobeda.ru/");
    }

    @Step("Get page title")
    public String getPageTitle() {
        return Selenide.title();
    }

    @Step("Check logo is displayed")
    public boolean isLogoDisplayed() {
        return logo.shouldBe(visible).isDisplayed();
    }

    @Step("Hover over 'Information' menu item")
    public InfoMenuPage hoverOverInfoMenu() {
        infoMenuItem.shouldBe(visible).hover();
        return new InfoMenuPage();
    }

    @Step("Close all popup banners")
    public void closeAllBanners() {
        try {
            closeAdsBannerButton.shouldBe(visible).click();
        } catch (Exception ignored) {}

        try {
            closeCookieBannerButton.shouldBe(visible).click();
        } catch (Exception ignored) {}
    }

    @Step("Scroll to search block")
    public SearchBlockPage scrollToSearchBlock() {
        searchBlock.shouldBe(exist).scrollIntoView("{block: 'center'}");
        $("input[placeholder='Откуда']").shouldBe(exist);
        return new SearchBlockPage();
    }

    @Step("Click on 'Booking Management' link in footer")
    public BookingManagementPage clickBookingManagementInFooter() {
        footer.shouldBe(exist, visible).scrollIntoView("{block: 'end'}");
        sleep(1000);
        bookingManagementLink.shouldBe(visible, enabled);
        sleep(500);
        bookingManagementLink.click();

        for (int i = 0; i < 10; i++) {
            String currentUrl = getCurrentUrl();
            if (currentUrl.contains("/services/booking-management")) {
                return new BookingManagementPage();
            }
            sleep(500);
        }

        throw new AssertionError("URL does not contain '/services/booking-management' after click. Current URL: "
                + getCurrentUrl());
    }
}