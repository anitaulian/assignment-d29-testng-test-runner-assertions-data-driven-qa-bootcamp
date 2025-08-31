package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    private WebDriver driver;
    private WebDriverWait wait;

    // Langkah 1: DataProvider berisi 4 set data (username, password, expected)
    @DataProvider(name = "loginCredentials")
    public Object[][] loginCredentials() {
        return TestUtils.getTestData("src/test/resources/data/login-test.xlsx", "login-test");
    }

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        wait = new WebDriverWait(driver, Duration.ofSeconds(8));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    // Langkah 2: Test terhubung ke DataProvider (akan dieksekusi 4x)
    @Test(dataProvider = "loginCredentials",
            description = "Data-driven login test di SauceDemo (success vs failure)")
    public void testLoginScenarios(String username, String password, String expected) {
        driver.get("https://www.saucedemo.com/");

        // isi kredensial
        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        if ("success".equalsIgnoreCase(expected)) {
            // sukses → ke inventory
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/inventory.html"),
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector(".title"))
            ));
            boolean onInventory = driver.getCurrentUrl().contains("/inventory.html")
                    || !driver.findElements(By.cssSelector(".title")).isEmpty();
            Assert.assertTrue(onInventory, "Login sukses: user harus berada di halaman inventory");
        } else if ("failure".equalsIgnoreCase(expected)) {
            // gagal → error muncul
            WebElement error = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']"))
            );
            Assert.assertTrue(error.isDisplayed(), "Login gagal: pesan error harus ditampilkan");
        } else {
            Assert.fail("Nilai expected tidak dikenali: " + expected);
        }
    }
}
