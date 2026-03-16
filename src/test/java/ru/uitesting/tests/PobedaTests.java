package ru.uitesting.tests;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.*;
import ru.uitesting.pages.*;

import static java.lang.Thread.sleep;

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
    @DisplayName("Page title verification")
    public void testPageTitle() {
        mainPage.open();
        String actualTitle = mainPage.getPageTitle();

        Assertions.assertTrue(actualTitle.contains("Авиакомпания «Победа»"));
        Assertions.assertTrue(actualTitle.contains("купить авиабилеты"));
    }

    @Test
    @Order(2)
    @DisplayName("Logo display verification")
    public void testLogoDisplayed() {
        mainPage.open();
        Assertions.assertTrue(mainPage.isLogoDisplayed());
    }

    @Test
    @Order(3)
    @DisplayName("Info menu dropdown verification")
    public void testInfoMenuPopup() {
        mainPage.open();
        mainPage.closeAllBanners();

        InfoMenuPage infoMenuPage = mainPage.hoverOverInfoMenu();

        Assertions.assertTrue(infoMenuPage.isExpandedAreaDisplayed());
        Assertions.assertTrue(infoMenuPage.hasAllRequiredTitles());
    }

    @Test
    @Order(4)
    @DisplayName("Search block and fields visibility verification")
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
    @DisplayName("Search with cities input and date field validation")
    public void testSearchWithCities() {
        mainPage.open();
        mainPage.closeAllBanners();

        SearchBlockPage searchBlock = mainPage.scrollToSearchBlock();

        searchBlock.enterFromCity("Москва");
        searchBlock.enterToCity("Санкт-Петербург");
        searchBlock.clickSearchButton();

        Assertions.assertTrue(searchBlock.isDepartureDateHighlightedRed());
    }

    @Test
    @Order(6)
    @DisplayName("Navigation to Booking Management section via footer")
    public void testBookingManagementNavigation() {
        mainPage.open();
        mainPage.closeAllBanners();

        BookingManagementPage bookingPage = mainPage.clickBookingManagementInFooter();

        Assertions.assertTrue(bookingPage.isOnBookingManagementPage());
    }

    @Test
    @Order(7)
    @DisplayName("Booking management page fields visibility verification")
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
    @DisplayName("Invalid data handling in booking management")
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
}