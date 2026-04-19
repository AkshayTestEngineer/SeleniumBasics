package com.playground;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo01_TestNGClass {
  @Test  								//TestNG annotation
  public void Test() throws InterruptedException {
	  System.setProperty("webdriver.chrome.driver", "C:\\Users\\aksha\\Projects\\drivers\\chromedriver\\chromedriver-win64\\chromedriver.exe");

	  //creating web driver instance
	  WebDriver driver;
	  driver = new ChromeDriver();

	  //hit the url
	  driver.get("https://www.qaplayground.com/");

	  //maximize the browser window
	  driver.manage().window().maximize();
	  Thread.sleep(2000);

	  //get the title of the web page
	  String title = driver.getTitle();
	  System.out.println("Title of the web page is: "+title);
	  Thread.sleep(2000);

	  //page source
//	  String pageSource = driver.getPageSource();
//	  System.out.println("pageSource: "+pageSource);


	  String pageSource = driver.getPageSource();
	  System.out.println("Page source length: " + pageSource.length());
	  System.out.println("First 200 chars: " + pageSource.substring(0, 200));


	  //current url
	  	Class cls = driver.getClass();
	  	System.out.println("Class Name: "+cls);

	  //close all the instances of the browser
	  driver.quit();
  }
}
