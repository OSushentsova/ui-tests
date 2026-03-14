//package ru.uitesting;
//
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.openqa.selenium.support.ui.FluentWait;
//import org.openqa.selenium.support.ui.Wait;
//import java.time.Duration;
//import java.util.List;
//import java.util.NoSuchElementException;
//import java.util.function.Function;
//
//public class PobedaAeroTest {
//    private WebDriver driver;
//    private WebDriverWait wait;
//
//    @BeforeEach
//    public void setUp() {
//        ChromeOptions options = new ChromeOptions();
//
//        // Скрываем автоматизацию для обхода captcha
//        options.addArguments("--disable-blink-features=AutomationControlled");
//        options.addArguments("--disable-blink-features=AutomationControlled");
//
//        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
//        options.setExperimentalOption("useAutomationExtension", false);
//
//        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
//
//        driver = new ChromeDriver(options);
//
//        ((JavascriptExecutor) driver).executeScript("Object.defineProperty(navigator, 'webdriver', {get: () => undefined})");
//
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        driver.manage().window().maximize();
//
//        System.out.println("Browser initialized with stealth settings");
//    }
//
//    @AfterEach
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//            System.out.println("Browser closed.");
//        }
//    }
//
//    @Test
//    public void testPobedaAeroLanguageSwitch() {
//
//        System.out.println("Step 1: Opening Google...");
//        driver.get("https://www.google.com");
//
//        WebElement searchBox = driver.findElement(By.name("q"));
//        searchBox.sendKeys("Сайт компании Победа");
//        searchBox.submit(); // Нажимает Enter
//        System.out.println("Step 1: Search query submitted.");
//
//        System.out.println("Step 2: Waiting for search results to load...");
//
//        WebElement firstLink = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//a[contains(@href, 'flypobeda.ru')]")
//                )
//        );
//
//        firstLink.click();
//        System.out.println("Step 2: First link clicked.");
//
//        String actualTitle = driver.getTitle();
//        String expectedTitle = "Авиакомпания «Победа» - купить авиабилеты онлайн, дешёвые билеты на самолёт, прямые и трансферные рейсы с пересадками";
//        Assertions.assertEquals(expectedTitle, actualTitle, "Page title does not match!");
//
//        System.out.println("Step 3: Custom waiting for text 'Полетели в Калининград'...");
//
//// Кастомное ожидание с помощью FluentWait
//        Wait<WebDriver> customWait = new FluentWait<>(driver)
//                .withTimeout(Duration.ofSeconds(120))
//                .pollingEvery(Duration.ofMillis(500))
//                .ignoring(NoSuchElementException.class);
//
//// Кастомное условие: ищем баннер с нужным текстом
//        WebElement bannerElement = customWait.until(new Function<WebDriver, WebElement>() {
//            public WebElement apply(WebDriver driver) {
//
//                List<WebElement> banners = driver.findElements(By.cssSelector("div.dp-1ihjhh6-root"));
//
//                for (WebElement banner : banners) {
//                    try {
//                        String bannerText = banner.getText().trim();
//                        if (bannerText.contains("Калининград") && banner.isDisplayed()) {
//                            System.out.println("Found target banner with text: \"" + bannerText + "\"");
//                            return banner;
//                        }
//                    } catch (Exception e) {
//                        continue;
//                    }
//                }
//                return null;
//            }
//        });
//
//        Assertions.assertNotNull(bannerElement,
//                "Banner with text containing 'Калининград' was not found after 30 seconds!");
//
//        Assertions.assertTrue(bannerElement.isDisplayed(), "Banner is not displayed!");
//
//        String actualText = bannerElement.getText().trim();
//        String expectedPhrase = "Полетели в Калининград";
//        Assertions.assertTrue(actualText.contains(expectedPhrase),
//                "Banner text does not contain '" + expectedPhrase + "'. Found: " + actualText);
//
//        System.out.println("Step 3: Text verified successfully! Found: \"" + actualText + "\"");
//
//        System.out.println("Step 4: Switching language to English...");
//
//        String currentUrl = driver.getCurrentUrl();
//        System.out.println("Current URL before switch: " + currentUrl);
//
//        WebElement langSwitcher = wait.until(
//                ExpectedConditions.elementToBeClickable(By.cssSelector("button.dp-11x0mgu-root-root"))
//        );
//        langSwitcher.click();
//        System.out.println("Language switcher clicked.");
//
//        WebElement englishOption = wait.until(
//                ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='menuitem' and contains(text(), 'English')]"))
//        );
//        englishOption.click();
//        System.out.println("English language selected.");
//
//        System.out.println("Waiting for '/en' to appear in URL...");
//        boolean enInUrl = new WebDriverWait(driver, Duration.ofSeconds(10))
//                .until(ExpectedConditions.urlContains("/en"));
//
//        Assertions.assertTrue(enInUrl, "URL does not contain '/en' after switching to English!");
//
//        String newUrl = driver.getCurrentUrl();
//        System.out.println("URL after switch: " + newUrl);
//        System.out.println("Step 4: Language switch verified successfully (URL contains /en)!");
//        System.out.println("TEST PASSED - All criteria met!");
//    }
//}
