package com.itcinfotech.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
	
 public static WebDriver driver;
	 
	@BeforeSuite
	public void setUp() {
 
		driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
		driver.manage().window().maximize();
	}
	@AfterSuite
	public void tearDown() {
 
		if (driver != null)
			driver.quit();
	}
}
 


