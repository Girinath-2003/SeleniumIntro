package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Parallel {
	WebDriver driver;
	
	@Test
	public void openZepto() {
		//https://www.zeptonow.com/
		driver = new ChromeDriver();
		driver.get("https://www.zeptonow.com/");
		driver.quit();

	}
	
	@Test
	public void openFlipkart() {
		//https://www.flipkart.com/
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.quit();

	}
	@Test
	public void openKFC() {
	//https://online.kfc.co.in/
		driver = new ChromeDriver();
		driver.get("https://online.kfc.co.in/");
		driver.quit();

	}

}
