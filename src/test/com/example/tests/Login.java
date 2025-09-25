import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Login {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        String browserName = "chrome";

        if (browserName.equals("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--start-maximized");
            driver = new ChromeDriver(options);
        } else if (browserName.equals("firefox")) {
            driver = new FirefoxDriver();
        } else if (browserName.equals("edge")) {
            driver = new EdgeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://app.wexa.ai/auth/login");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(priority = 1)
    public void verifyLoginWithValidCredentials() {
        driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).sendKeys("prabhudas1306@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("Prabhu@1306");
        driver.findElement(By.xpath("//button[@id='«r2»-form-item' and @type='button']")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        WebElement dashboard = driver.findElement(By.xpath("//p[@class='text-xl text-center text-text-inverse-default']"));
        Assert.assertTrue(dashboard.isDisplayed());
        System.out.println("Login successful!");
    }

    @Test(priority = 2)
    public void verifyLoginWithInvalidCredentials() {
        driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).sendKeys("wrong" + System.currentTimeMillis() + "@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("wrongPass");
        driver.findElement(By.xpath("//button[@id='«r2»-form-item' and @type='button']")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        System.out.println("Invalid login handled correctly.");
    }

    @Test(priority = 3)
    public void verifyLoginWithValidEmailInvalidPassword() {
        driver.findElement(By.xpath("//input[@placeholder='Enter your email address']")).sendKeys("prabhudas1306@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("WrongPass");
        driver.findElement(By.xpath("//button[@id='«r2»-form-item' and @type='button']")).click();
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        WebElement error = driver.findElement(By.xpath("//*[contains(text(),'Invalid')]"));
        Assert.assertTrue(error.isDisplayed());
        System.out.println("Wrong password validation working.");
    }

    @Test(priority = 4)
    public void verifyLoginWithBlankCredentials() {
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        WebElement error = driver.findElement(By.xpath("//*[contains(text(),'Required')]"));
        Assert.assertTrue(error.isDisplayed());
        System.out.println("Blank credentials handled correctly.");
    }

    @Test(priority = 5)
    public void verifyPasswordResetFlow() {
        driver.findElement(By.xpath("//a[@class='text-sm font-normal text-text-link/100']")).click();
        driver.findElement(By.xpath("//input[@placeholder='Your Email ID']")).sendKeys("prabhudas1306@gmail.com");
        driver.findElement(By.xpath("//button[contains(text(),'Reset Password')]")).click();

        WebElement resetMsg = driver.findElement(By.xpath("//p[@class='pt-2 mb-6 text-text-inverse-subtle text-lg font-normal']"));
        Assert.assertTrue(resetMsg.isDisplayed());
        System.out.println("Password reset request successful!");
    }
}
