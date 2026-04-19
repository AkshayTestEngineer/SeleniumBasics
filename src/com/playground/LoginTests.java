package com.playground;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LoginTests {
	//initializing WebDriver interface globally so that the object can be used in all methods
	WebDriver driver;
	String url = "https://automationexercise.com/";

	@Test
	public void test() throws InterruptedException {

		WebElement loginBtn = driver.findElement(By.xpath("//div[@class='shop-menu pull-right']//i[@class='fa fa-lock']"));
		loginBtn.click();
		Thread.sleep(200);

		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[2]")).sendKeys("akshay@example.com");
		Thread.sleep(200);
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[3]")).sendKeys("Akshay@123");
		Thread.sleep(200);

		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/button")).click();
		Thread.sleep(200);


		String title = driver.getTitle();
		System.out.println("Title of the page: "+title);

		//Assertion
		//hard assert
		AssertJUnit.assertEquals(title, "Automation Exercise");

		//soft Assert
		SoftAssert softassert = new SoftAssert();
		AssertJUnit.assertEquals(title, "Automation Exercise");

		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();
		Thread.sleep(1000);
		System.out.println("Hello");

		softassert.assertAll();

	}
	@BeforeMethod
	public void beforeMethod() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\aksha\\Projects\\drivers\\chromedriver\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();

		driver.get(url);
		driver.manage().window().maximize();
	}

	@AfterMethod
	public void afterMethod() {
		driver.quit();
	}

}
