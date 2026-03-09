//package ru.uitesting;
//
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import java.time.Duration;
//
//public class PikabuLoginTest {
//    private WebDriver driver;
//    private WebDriverWait wait;
//
//    @BeforeEach
//    public void setUp() {
//        driver = new ChromeDriver();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
//        wait = new WebDriverWait(driver, Duration.ofSeconds(4));
//        driver.manage().window().maximize();
//        driver.get("https://pikabu.ru/");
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
//    public void testPikabuLoginWithInvalidCredentials() {
//
//        String actualTitle = driver.getTitle();
//        String expectedTitle = "Горячее – самые интересные и обсуждаемые посты | Пикабу";
//        Assertions.assertEquals(expectedTitle, actualTitle, "Page title does not match!");
//
//        WebElement loginButton = driver.findElement(By.className("header-right-menu__login-button"));
//        loginButton.click();
//        System.out.println("Main page 'Login' button clicked");
//
//        WebElement modalWindow = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.className("auth-modal"))
//        );
//        Assertions.assertTrue(modalWindow.isDisplayed(), "Authorization modal window is not displayed!");
//
//        System.out.println("Authorization modal window is displayed");
//
//        WebElement loginField = modalWindow.findElement(By.cssSelector("input[name='username']"));
//        WebElement passwordField = modalWindow.findElement(By.cssSelector("input[name='password']"));
//        WebElement submitButton = modalWindow.findElement(By.cssSelector("button[type='submit']"));
//
//        Assertions.assertTrue(loginField.isDisplayed(), "Login field is not displayed!");
//        Assertions.assertTrue(passwordField.isDisplayed(), "Password field is not displayed!");
//        Assertions.assertTrue(submitButton.isDisplayed(), "Submit button is not displayed!");
//
//        System.out.println("Step 4: All authorization modal elements verified");
//
//        loginField.sendKeys("Qwerty");
//        passwordField.sendKeys("Qwerty");
//        submitButton.click();
//
//        System.out.println("Data entered and form submitted");
//
//        WebElement captchaPopup = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[data-captcha-popup]"))
//        );
//
//        Assertions.assertTrue(captchaPopup.isDisplayed(), "Captcha popup is not displayed");
//        System.out.println("Captcha popup appeared");
//
//        WebElement captchaTitle = captchaPopup.findElement(By.cssSelector(".PopupContent__title--JCrNRc55"));
//        String expectedTitleText = "Подтвердите, что вы не робот!";
//        String actualTitleText = captchaTitle.getText().trim(); // trim() убирает лишние пробелы
//
//        Assertions.assertEquals(expectedTitleText, actualTitleText, "Popup title does not match");
//        System.out.println("Popup title verified \"" + actualTitleText + "\"");
//
//        WebElement captchaSubtitle = captchaPopup.findElement(By.cssSelector(".PopupContent__subtitle--rD2WDFh8"));
//        String expectedSubtitlePart = "Задания — простая формальность";
//        String actualSubtitleText = captchaSubtitle.getText();
//
//        Assertions.assertTrue(actualSubtitleText.contains(expectedSubtitlePart),
//                "Subtitle does not contain expected text. Actual: " + actualSubtitleText);
//        System.out.println("Popup subtitle verified");
//    }
//}