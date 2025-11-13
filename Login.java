package com.itcinfotech.Pages;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.itcinfotech.base.BaseTest;

public class Login extends BaseTest{

	@Test
	public void loginTest() throws InterruptedException {

		driver.findElement(By.xpath("//a[text()='Log in']")).click();	
     Thread.sleep(5000);
	 driver.findElement(By.xpath("//input[@class='email']")).sendKeys("Divya.Raj@itcinfotech.com");
	 Thread.sleep(5000);

 driver.findElement(By.cssSelector("input[name='Password']")).sendKeys("Tolu1234");
 Thread.sleep(5000);

 driver.findElement(By.xpath("//button[@class='button-1 login-button']")).click();
 Thread.sleep(3000);

}
}
