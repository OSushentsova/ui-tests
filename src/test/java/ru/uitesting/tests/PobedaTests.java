package ru.uitesting.tests;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import ru.uitesting.pages.*;

@Epic("UI tests for flypobeda.ru website")
@DisplayName("Test suite for Pobeda airline website main functionality")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PobedaTests {
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        mainPage = new MainPage();
    }

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @Order(1)
    @Feature("Main Page")
    @Description("Verify main page title")
    @Severity(SeverityLevel.BLOCKER)
    public void testPageTitle() {
        mainPage.open();
        String actualTitle = mainPage.getPageTitle();

        Assertions.assertTrue(actualTitle.contains("Авиакомпания «Победа»"));
        Assertions.assertTrue(actualTitle.contains("купить авиабилеты"));
    }

    @Test
    @Order(2)
    @Feature("Main Page")
    @Description("Verify logo is displayed on main page")
    @Severity(SeverityLevel.CRITICAL)
    public void testLogoDisplayed() {
        mainPage.open();
        Assertions.assertTrue(mainPage.isLogoDisplayed());
    }

    @Test
    @Order(3)
    @Feature("Info Menu")
    @Description("Verify dropdown menu appears when hovering over 'Information' menu item")
    @Severity(SeverityLevel.NORMAL)
    public void testInfoMenuPopup() {
        mainPage.open();
        mainPage.closeAllBanners();

        InfoMenuPage infoMenuPage = mainPage.hoverOverInfoMenu();

        Assertions.assertTrue(infoMenuPage.isExpandedAreaDisplayed());
        Assertions.assertTrue(infoMenuPage.hasAllRequiredTitles());
    }

    @Test
    @Order(4)
    @Feature("Flight Search")
    @Description("Verify all fields in flight search block are displayed")
    @Severity(SeverityLevel.CRITICAL)
    public void testSearchBlockVisibility() {
        mainPage.open();
        mainPage.closeAllBanners();

        SearchBlockPage searchBlock = mainPage.scrollToSearchBlock();

        Assertions.assertTrue(searchBlock.isFromFieldDisplayed());
        Assertions.assertTrue(searchBlock.isToFieldDisplayed());
        Assertions.assertTrue(searchBlock.isDepartureDateFieldDisplayed());
        Assertions.assertTrue(searchBlock.isReturnDateFieldDisplayed());
    }

    @Test
    @Order(5)
    @Feature("Flight Search")
    @Description("Verify search with city input and date field validation")
    @Severity(SeverityLevel.CRITICAL)
    public void testSearchWithCities() {
        mainPage.open();
        mainPage.closeAllBanners();

        SearchBlockPage searchBlock = mainPage.scrollToSearchBlock();

        searchBlock.enterFromCity("Москва");
        searchBlock.enterToCity("Санкт-Петербург");
        searchBlock.clickSearchButton();

        sleep(2000);

        Assertions.assertTrue(searchBlock.isDepartureDateHighlightedRed());
    }

    @Test
    @Order(6)
    @Feature("Booking Management")
    @Description("Verify navigation to Booking Management section via footer link")
    @Severity(SeverityLevel.NORMAL)
    public void testBookingManagementNavigation() {
        mainPage.open();
        mainPage.closeAllBanners();

        BookingManagementPage bookingPage = mainPage.clickBookingManagementInFooter();

        Assertions.assertTrue(bookingPage.isOnBookingManagementPage());
    }

    @Test
    @Order(7)
    @Feature("Booking Management")
    @Description("Verify all fields on Booking Management page are displayed")
    @Severity(SeverityLevel.NORMAL)
    public void testBookingManagementPageElements() {
        mainPage.open();
        mainPage.closeAllBanners();

        BookingManagementPage bookingPage = mainPage.clickBookingManagementInFooter();

        Assertions.assertTrue(bookingPage.isBookingNumberFieldDisplayed());
        Assertions.assertTrue(bookingPage.isLastNameFieldDisplayed());
        Assertions.assertTrue(bookingPage.isSearchButtonDisplayed());
    }

    @Test
    @Order(8)
    @Feature("Booking Management")
    @Description("Verify invalid data handling in booking management (positive scenario - test should pass)")
    @Severity(SeverityLevel.CRITICAL)
    public void testBookingWithInvalidData() {
        String bookingNumber = "XXXXXX";
        String lastName = "Qwerty";

        mainPage.open();
        mainPage.closeAllBanners();

        BookingManagementPage bookingPage = mainPage.clickBookingManagementInFooter();

        bookingPage.enterBookingNumber(bookingNumber);
        bookingPage.enterLastName(lastName);
        bookingPage.clickSearchButton();

        bookingPage.switchToNewTab();

        Assertions.assertTrue(bookingPage.isOnTicketPage(bookingNumber, lastName));

        bookingPage.closeCookieBanner();
        bookingPage.clickAgreeCheckbox();
        bookingPage.clickFindOrderButton();

        Assertions.assertTrue(bookingPage.isErrorMessageDisplayed());
        Assertions.assertEquals("Заказ с указанными параметрами не найден",
                bookingPage.getErrorMessageText());
    }

    @Test
    @Order(9)
    @Feature("Demonstration")
    @Description("Explicitly failing test to demonstrate Allure report")
    @Severity(SeverityLevel.MINOR)
    public void testExplicitlyFailingTest() {
        mainPage.open();
        mainPage.closeAllBanners();

        Assertions.assertTrue(false, "This test is intentionally failed to demonstrate Allure report");
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}