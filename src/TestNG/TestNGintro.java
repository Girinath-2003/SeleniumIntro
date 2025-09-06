package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TestNGintro {
	WebDriver driver;
	
	@BeforeSuite
	public void Login() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
	}
	
	
	@Test()
	public void getTitle() {
		String text=driver.findElement(By.className("post-title")).getText();
		Assert.assertEquals(text, "Logged In Successfully");
		driver.findElement(By.className("wp-block-button__link")).click();
		
	}
	
	
	@AfterSuite
	public void TearDown() {
		driver.quit();
	}
}
