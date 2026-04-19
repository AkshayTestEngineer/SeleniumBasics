package com.playground;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class brokenLinks {
	WebDriver driver;
	String url;
	
  @Test
  public void test() {
	  JavascriptExecutor js = (JavascriptExecutor)driver;
	  js.executeScript("document.body.style.zoom='50%'");
	  
	  List<WebElement> links = driver.findElements(By.tagName("a"));
	  for(WebElement link:links)
	  {
		  String url = link.getAttribute("href");
	  
	  try {
		  HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
		  connection.setRequestMethod("HEAD");
		  connection.connect();
		  int responseCode = connection.getResponseCode();
		  if(responseCode>=400)
		  {
			  System.out.println("Broken URL: "+url);
		  }else{
			  System.out.println("Valid URL: "+url);			  
		  }
	  } catch(Exception e) {
		  System.out.println(url + "is INVALID."+ e.getMessage());
	  }
	  }
	  
  }
  @BeforeMethod
  @Parameters("url")
  public void beforeMethod(@Optional("https://www.qaplayground.com/") String url) {
	  this.url = url;
	  System.setProperty("webdriver.chrome.driver","C:\\Users\\aksha\\Projects\\drivers\\chromedriver\\chromedriver-win64\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get(url);
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
