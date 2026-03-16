//package ru.uitesting.tests;
//
//import org.junit.jupiter.api.*;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.JavascriptExecutor;
//import ru.uitesting.pages.MainPage;
//import ru.uitesting.pages.BookingManagementPage;
//
//import java.time.Duration;
//
//public class PobedaBookingTest {
//    private WebDriver driver;
//    private MainPage mainPage;
//
//    @BeforeEach
//    public void setUp() {
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--disable-blink-features=AutomationControlled");
//        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
//        options.setExperimentalOption("useAutomationExtension", false);
//
//        driver = new ChromeDriver(options);
//
//        ((JavascriptExecutor) driver).executeScript(
//                "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
//        );
//
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.manage().window().maximize();
//
//        mainPage = new MainPage(driver);
//    }
//
//    @AfterEach
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//
//    @Test
//    public void testPageTitle() {
//        mainPage.open();
//        String actualTitle = mainPage.getPageTitle();
//
//        Assertions.assertTrue(actualTitle.contains("Авиакомпания «Победа»"));
//        Assertions.assertTrue(actualTitle.contains("купить авиабилеты"));
//    }
//
//    @Test
//    public void testLogoDisplayed() {
//        mainPage.open();
//        Assertions.assertTrue(mainPage.isLogoDisplayed());
//    }
//
//    @Test
//    public void testBookingManagementNavigation() {
//        mainPage.open();
//        mainPage.closeAllBanners();
//
//        BookingManagementPage bookingPage = mainPage.clickBookingManagementInFooter();
//
//        Assertions.assertTrue(bookingPage.isOnBookingManagementPage());
//    }
//
//    @Test
//    public void testBookingManagementPageElements() {
//        mainPage.open();
//        mainPage.closeAllBanners();
//
//        BookingManagementPage bookingPage = mainPage.clickBookingManagementInFooter();
//
//        Assertions.assertTrue(bookingPage.isBookingNumberFieldDisplayed());
//        Assertions.assertTrue(bookingPage.isLastNameFieldDisplayed());
//        Assertions.assertTrue(bookingPage.isSearchButtonDisplayed());
//    }
//
//    @Test
//    public void testBookingWithInvalidData() {
//        String bookingNumber = "XXXXXX";
//        String lastName = "Qwerty";
//
//        mainPage.open();
//        mainPage.closeAllBanners();
//
//        BookingManagementPage bookingPage = mainPage.clickBookingManagementInFooter();
//
//        bookingPage.enterBookingNumber(bookingNumber);
//        bookingPage.enterLastName(lastName);
//        bookingPage.clickSearchButton();
//
//        bookingPage.switchToNewTab();
//
//        Assertions.assertTrue(bookingPage.isOnTicketPage(bookingNumber, lastName));
//
//        bookingPage.closeCookieBanner();
//        bookingPage.clickAgreeCheckbox();
//        bookingPage.clickFindOrderButton();
//
//        Assertions.assertTrue(bookingPage.isErrorMessageDisplayed());
//        Assertions.assertEquals("Заказ с указанными параметрами не найден",
//                bookingPage.getErrorMessageText());
//    }
//}