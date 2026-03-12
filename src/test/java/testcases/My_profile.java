package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class My_profile {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.flipkart.com");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Close login popup
		try {
			wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//button[contains(text(),'✕')]"))).click();
		} catch (Exception e) {
			System.out.println("Popup not displayed");
		}

		
		// Click Home & Furniture category
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@class='css-1rynq56 r-dnmrzs r-1udh08x r-1udbk01 r-3s2u2q r-1iln25a'][normalize-space()='Home']"))).click();
		// Page Scroll
				JavascriptExecutor js = (JavascriptExecutor) driver;

				js.executeScript("window.scrollBy(0,100)");

				Thread.sleep(2000);

				js.executeScript("window.scrollBy(0,500)");

				Thread.sleep(2000);

				js.executeScript("window.scrollBy(0,1000)");
	}
}