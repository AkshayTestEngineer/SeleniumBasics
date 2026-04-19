package com.demoqa;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class frames {

	WebDriver driver;
	String url;

	@BeforeMethod
	@Parameters("url")
	public void beforeMethod(@Optional("https://demoqa.com/") String url) throws InterruptedException {
		this.url = url;
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\aksha\\Projects\\drivers\\chromedriver\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));

		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("document.body.style.zoom='50%'");
		Thread.sleep(500);
	}
	@Test
	public void f() throws InterruptedException {
		WebElement elements = driver.findElement(By.xpath("(//div[@class='card mt-4 top-card']//div[@class='avatar mx-auto white'])[1]"));
		//scroll till the element is visible
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", elements);
		elements.click();
		Thread.sleep(200);

		WebElement frameDD = driver.findElement(By.xpath("//div[contains(text(),'Alerts, Frame & Windows')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", frameDD);
		frameDD.click();

		driver.findElement(By.xpath("//span[starts-with(text(),'Frames')]")).click();
		Thread.sleep(200);

		String title = driver.getTitle();
		System.out.println("Title of the page is: "+title);

		//Switch to the frame using the index number
		driver.switchTo().frame(1);
		Thread.sleep(5000);

		String frame1Text = driver.findElement(By.xpath("//h1[@id='sampleHeading']")).getText();
		System.out.println("Text from frame1: "+frame1Text);

		//Switch back to the parent frame
		driver.switchTo().parentFrame();

		//Try to switch to another frame using frame name
		driver.switchTo().frame("frame2");
		String frame2Text = driver.findElement(By.xpath("//h1[@id='sampleHeading']")).getText();
		System.out.println("Text from frame2: "+frame2Text);
		Thread.sleep(5000);

	}
  	@AfterMethod
  	public void afterMethod() {
		driver.quit();
	}

}
