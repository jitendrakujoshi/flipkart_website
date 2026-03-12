package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class signup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.flipkart.com");

		System.out.println(driver.getTitle());
		
		Thread.sleep(4000);

		// Click Create Account
		driver.findElement(By.xpath("//a[normalize-space()='New to Flipkart? Create an account']")).click();
		driver.findElement(By.xpath("//input[@class='c3Bd2c yXUQVt']")).sendKeys("7690095008");
		driver.findElement(By.xpath("//span[normalize-space()='CONTINUE']")).click();

		driver.quit();

	}

}
