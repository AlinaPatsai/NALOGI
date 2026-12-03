package com.example.var15.e2e;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.*;

/**
 * E2E против УЖЕ ЗАПУЩЕННОГО приложения (docker compose up).
 * Запуск: mvn test -Pe2e   (опционально -De2e.baseUrl=http://localhost:8080)
 * Селекторы по name-атрибутам форм из проекта; при необходимости поправьте под свои JSP.
 */
@Tag("e2e")
class UserFlowE2ETest {
    private static final String BASE = System.getProperty("e2e.baseUrl", "http://localhost:8080");
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        ChromeOptions o = new ChromeOptions();
        o.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1366,900");
        driver = new ChromeDriver(o);   // Selenium Manager сам скачает chromedriver
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() { if (driver != null) driver.quit(); }

    private void type(String name, String value) {
        var el = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(name)));
        el.clear();
        el.sendKeys(value);
    }

    private void login(String user, String pass) {
        driver.get(BASE + "/login");
        type("username", user);
        type("password", pass);
        driver.findElement(By.name("password")).submit();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
    }

    private void logout() {
        driver.findElement(By.cssSelector("form[action$='/logout']")).submit();
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    @Test
    @DisplayName("Регистрация -> вход -> расчёт налога -> история в кабинете -> выход")
    void fullUserScenario() {
        String suffix = String.valueOf(ThreadLocalRandom.current().nextInt(10_000_000, 99_999_999));
        String username = "e2e_" + suffix;
        String taxpayerName = "Тестов E2E " + suffix;
        String inn = "77" + String.format("%010d", ThreadLocalRandom.current().nextLong(1_000_000_000L));

        // подготовка: админ заводит налогоплательщика
        login("admin", "admin123");
        driver.get(BASE + "/taxpayers/new");
        type("fullName", taxpayerName);
        type("inn", inn);
        type("children", "0");
        driver.findElement(By.name("inn")).submit();
        wait.until(ExpectedConditions.urlContains("/taxpayers"));
        assertTrue(driver.getPageSource().contains(taxpayerName), "налогоплательщик должен появиться в списке");
        logout();

        // 1. главная -> страница авторизации
        driver.get(BASE + "/");
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href$='/login']"))).click();
        wait.until(ExpectedConditions.urlContains("/login"));

        // регистрация нового пользователя
        driver.get(BASE + "/register");
        type("username", username);
        type("email", username + "@example.com");
        type("password", "secret123");
        type("confirmPassword", "secret123");
        driver.findElement(By.name("confirmPassword")).submit();
        wait.until(ExpectedConditions.urlContains("registered"));

        // 2. вход и проверка интерфейса
        login(username, "secret123");
        driver.get(BASE + "/");
        assertTrue(driver.getPageSource().contains(username), "в шапке должно быть имя пользователя");
        assertTrue(driver.findElements(By.cssSelector("a[href$='/login']")).isEmpty(),
                "ссылка «Войти» должна исчезнуть");

        // 3. бизнес-сценарий: расчёт налога
        driver.get(BASE + "/tax-calculation");
        driver.findElement(By.xpath("//select[@name='taxpayerId']/option[contains(., '" + taxpayerName + "')]")).click();
        type("year", String.valueOf(LocalDate.now().getYear()));
        driver.findElement(By.name("year")).submit();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(., '" + taxpayerName + "')]")));

        // запись появилась в личном кабинете
        driver.get(BASE + "/cabinet");
        assertTrue(driver.getPageSource().contains(taxpayerName), "расчёт должен попасть в историю кабинета");

        // обычному пользователю админка недоступна
        driver.get(BASE + "/admin");
        assertTrue(driver.getPageSource().contains("403") || driver.getTitle().contains("403"));

        // 4. выход
        driver.get(BASE + "/");
        logout();
        driver.get(BASE + "/");
        assertFalse(driver.findElements(By.cssSelector("a[href$='/login']")).isEmpty(),
                "после выхода снова видна ссылка «Войти»");
    }
}
