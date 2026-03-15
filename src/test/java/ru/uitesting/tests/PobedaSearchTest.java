//package ru.uitesting.tests;
//
//import org.junit.jupiter.api.*;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.JavascriptExecutor;
//import ru.uitesting.pages.MainPage;
//import ru.uitesting.pages.SearchBlockPage;
//
//import java.time.Duration;
//
//public class PobedaSearchTest {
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
//    public void testSearchBlockVisibility() {
//        mainPage.open();
//        mainPage.closeAllBanners();
//
//        SearchBlockPage searchBlock = mainPage.scrollToSearchBlock();
//
//        Assertions.assertTrue(searchBlock.isFromFieldDisplayed());
//        Assertions.assertTrue(searchBlock.isToFieldDisplayed());
//        Assertions.assertTrue(searchBlock.isDepartureDateFieldDisplayed());
//        Assertions.assertTrue(searchBlock.isReturnDateFieldDisplayed());
//    }
//
//    @Test
//    public void testSearchWithCities() {
//        mainPage.open();
//        mainPage.closeAllBanners();
//
//        SearchBlockPage searchBlock = mainPage.scrollToSearchBlock();
//
//        searchBlock.enterFromCity("Москва");
//        searchBlock.enterToCity("Санкт-Петербург");
//        searchBlock.clickSearchButton();
//
//        Assertions.assertTrue(searchBlock.isDepartureDateHighlightedRed());
//    }
//}