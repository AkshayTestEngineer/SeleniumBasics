package com.demoqa;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class dragAndDrop {
	WebDriver driver;
	String url;

  @Test
  public void f() throws InterruptedException {
	  driver.findElement(By.xpath("//h5[text()='Interactions']")).click();
	  Thread.sleep(200);
	  driver.findElement(By.xpath("//span[@class='text' and text()='Droppable']")).click();
	  Thread.sleep(200);
	  String pgTitle = driver.findElement(By.xpath("//h1[text()='Droppable']")).getText();
	  WebElement srcElement = driver.findElement(By.xpath("//div[@id='draggable' and text()='Drag Me']"));
	  WebElement destElement = driver.findElement(By.xpath("(//div[@id='droppable' and @class='drop-box ui-droppable'])[1]"));
	  if(pgTitle.equals("Droppable"))
	  {
		  System.out.println("Welcome!! to the Dropable page.");
		//Create a reference for the Actions class
		  Actions action = new Actions(driver);
		  Thread.sleep(2000);
		//Use the dragAndDrop method and provide arguments as the from element and to element
		 //action.dragAndDrop(srcElement, destElement).build().perform();
		  action.clickAndHold(srcElement)
	      .moveToElement(destElement)
	      .release()
	      .build()
	      .perform();

		  Thread.sleep(5000);
	  }
	  else
	  {
		  System.out.println("You are on the wrong page.");
	  }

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
