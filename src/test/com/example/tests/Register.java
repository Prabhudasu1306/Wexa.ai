import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Register {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.get("https://app.wexa.ai/auth/register");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public String generateEmail() {
        return "prabhudasu_" + System.currentTimeMillis() + "@gmail.com";
    }

    public void fillForm(String email, String password) {
        driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).clear();
        driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).clear();
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys(password);
        driver.findElement(By.xpath("//button[@id='«r2»-form-item' and @type='button']")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Test(priority = 1)
    public void registerWithMandatoryFields() {
        String email = generateEmail();
        String password = "Test@1234";
        fillForm(email, password);
        System.out.println("===== Test: Register with Mandatory Fields =====");
        System.out.println("Registered with: " + email);
        Assert.assertTrue(driver.getCurrentUrl().contains("app.wexa.ai"));
    }

    @Test(priority = 2)
    public void registerWithExistingEmail() {
        String email = "already.used@gmail.com";
        String password = "Test@1234";
        fillForm(email, password);
        List<WebElement> errors = driver.findElements(By.xpath("//*[contains(text(),'already exists')]"));
        System.out.println("===== Test: Register with Existing Email =====");
        for (WebElement e : errors) {
            System.out.println("Error: " + e.getText());
            Assert.assertTrue(!e.getText().isEmpty());
        }
    }



    @Test(priority = 3)
    public void registerWithBlankFields() {
        driver.findElement(By.xpath("//button[@id='«r2»-form-item' and @type='button']")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        List<WebElement> errors = driver.findElements(By.xpath("//p[contains(@id,'-form-item-message')]"));
        System.out.println("===== Test: Register with Blank Fields =====");
        for (WebElement e : errors) {
            System.out.println("Error: " + e.getText());
            Assert.assertTrue(!e.getText().isEmpty());
        }
    }
    @Test(priority = 4)
    public void verifyLoginInvalidEmail() {
        driver.findElement(By.xpath("//input[@placeholder='Enter your email address']"))
                .sendKeys("das1306gmail.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[contains(text(),'Invalid email')]")
                )
        );

        Assert.assertTrue(errorMessage.isDisplayed(),
                "Invalid email error message is not displayed!");
    }


}
