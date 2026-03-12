package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.flipkart.com");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Mobile number field
		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//input[@type='text']")))
				.sendKeys("7690095008");

		// Request OTP button
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(text(),'Request OTP')]")))
				.click();
		

	}
}