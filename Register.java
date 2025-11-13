package com.itcinfotech.Pages;


import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.itcinfotech.base.BaseTest;

public class Register extends BaseTest{
	@Test
	public void loginTest() throws InterruptedException {
	
		driver.findElement(By.xpath("//a[@class=\"ico-register\"]")).click();
		Thread.sleep(3000);

	    driver.findElement(By.xpath("//input[@id='gender-female']")).click();
	    Thread.sleep(5000);

	      
	   driver.findElement(By.cssSelector("input[name='FirstName']")).sendKeys("Allen");
	   Thread.sleep(5000);

	      
	    driver.findElement(By.cssSelector("input[name='LastName']")).sendKeys("Sharma");
	    Thread.sleep(5000);

	   driver.findElement(By.cssSelector("input[name='Email']")).sendKeys("Divya.Raj@itcinfotech.com");
	   Thread.sleep(5000);

	      
	    driver.findElement(By.cssSelector("input[name='Company']")).sendKeys("ITC");
	    Thread.sleep(5000);

	      
	   driver.findElement(By.cssSelector("input[name='Password']")).sendKeys("Tolu1234");
	   Thread.sleep(5000);

	      
	    driver.findElement(By.cssSelector("input[name='ConfirmPassword']")).sendKeys("Tolu1234");
	    Thread.sleep(5000);

	      
	    
	  driver.findElement(By.xpath("//button[@name='register-button']")).click();
	  Thread.sleep(3000);

	      
	    }
	    
	    
	    
	   
}


