package com.demoqa;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class dynamicWebElements {
	WebDriver driver;
	String url;

  @Test
  public void f() {
	//Create an explicit wait for a maximum of 8 seconds
	  //WebDriverWait wait = new WebDriverWait(driver, 10);		//old syntax
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));	//New Syntax (Selenium 4+)
	  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("")));
  }
  @BeforeMethod
  @Parameters("url")
  public void beforeMethod(@Optional("https://demoqa.com/") String url) throws InterruptedException {
	  this.url = url;
	  System.setProperty("webdriver.chrome.driver","C:\\Users\\aksha\\Projects\\drivers\\chromedriver\\chromedriver-win64\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get(url);
	  JavascriptExecutor js = (JavascriptExecutor)driver;
	  js.executeScript("document.body.style.zoom='50%'");
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	  Thread.sleep(200);
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
