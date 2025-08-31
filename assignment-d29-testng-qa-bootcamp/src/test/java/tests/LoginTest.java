package tests;

import core.DriverManager;
import core.TestUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class LoginTest {

    private WebDriver driver;
    private WebDriverWait wait;

    // Langkah 1: DataProvider (username, password, expected)
    @DataProvider(name = "loginCredentials")
    public Object[][] loginCredentials() {
        return TestUtils.getTestData("src/test/resources/data/login-test.xlsx", "login-test");
    }

    // Inisialisasi driver via DriverManager, bisa pilih browser dari suite
    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        DriverManager.initDriver(browser);
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        wait = new WebDriverWait(driver, Duration.ofSeconds(8));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    // Langkah 2: hubungkan test ke DataProvider (dieksekusi 1x per baris data)
    @Test(dataProvider = "loginCredentials",
            description = "Data-driven login test di SauceDemo (success vs failure)")
    public void testLoginScenarios(String username, String password, String loginStatus) {
        driver.get("https://www.saucedemo.com/");

        // isi kredensial
        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        // Langkah 3: verifikasi hasil
        if ("success".equalsIgnoreCase(loginStatus)) {
            // tunggu sampai URL berubah ke inventory
            wait.until(ExpectedConditions.urlContains("/inventory.html"));

            // pastikan benar2 di inventory
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("/inventory.html"),
                    "Login sukses: user harus berada di halaman inventory"
            );

        } else if ("failure".equalsIgnoreCase(loginStatus)) {
            // tunggu pesan error muncul
            WebElement error = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='error']"))
            );

            // pastikan pesan error terlihat
            Assert.assertTrue(error.isDisplayed(),
                    "Login gagal: pesan error harus ditampilkan");

        } else {
            Assert.fail("Nilai expected tidak dikenali: " + loginStatus);
        }
    }
}
