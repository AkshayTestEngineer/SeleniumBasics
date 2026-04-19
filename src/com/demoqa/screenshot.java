package com.demoqa;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class screenshot {
	WebDriver driver;
	String url;
	
	@Test
	 public void f() throws InterruptedException, IOException {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("document.body.style.zoom='50%'");	
		Thread.sleep(2000);
		//Typecast the driver reference variable with TakesScreenshot to access the methods from the TakesScreenshot interface
		//getScreenshotAs method will take an argument for the output type of file
		File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);	
		
		try {
			//Using the FileUtils class, copy the generated screenshot file to any location
			FileUtils.copyFile(srcFile, new File("C:\\Users\\aksha\\Desktop\\qaplayground.jpg"));	
		}catch(IOException e) {
			System.out.println("Exception Message: "+e.getMessage());
		}
		
		System.out.println("Screen shot captured successfully.");
	 }
	
	@BeforeMethod
	@Parameters("url")
	 public void beforeMethod(@Optional("https://www.qaplayground.com/") String url) throws InterruptedException {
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
