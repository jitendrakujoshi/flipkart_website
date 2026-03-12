package testcases;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FlipkartCartTest {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://www.flipkart.com");

        // Close login popup
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'✕')]"))).click();
        } catch (Exception e) {
            System.out.println("Popup not displayed");
        }

        // Search product
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")))
                .sendKeys("iphone");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Click first product
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[contains(text(),'Apple iPhone')])[1]"))).click();

        // Switch to new tab
        String mainWindow = driver.getWindowHandle();

        Set<String> windows = driver.getWindowHandles();

        for (String win : windows) {
            if (!win.equals(mainWindow)) {
                driver.switchTo().window(win);
            }
        }

        // Click Add to Cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[.//text()='Add to cart']"))).click();

    }
}