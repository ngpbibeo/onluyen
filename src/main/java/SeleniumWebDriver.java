import org.openqa.selenium.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
public class SeleniumWebDriver {
    WebDriver driver;

    @BeforeEach
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void testDangNhapVaThemGioHang(){
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("inventory.html"));

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        String soLuong = driver.findElement(By.className("shopping_cart_badge")).getText();
        assertEquals("1", soLuong);
    }

    @AfterEach
    public void teardown(){
        if(driver!= null){
            driver.quit();
        }
    }
}
