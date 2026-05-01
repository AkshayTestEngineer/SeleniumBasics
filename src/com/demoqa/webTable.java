package com.demoqa;

import java.time.Duration;
import java.util.List;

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

public class webTable {
	//Creating the reference for WebDriver interface.
	WebDriver driver;
	String url;
	
  @Test
  public void f() throws InterruptedException {
	  driver.findElement(By.xpath("(//div[@class='card mt-4 top-card']//div[@class='avatar mx-auto white'])[1]")).click();
	  Thread.sleep(1000);

	  driver.findElement(By.xpath("//span[contains(text(),'Web Tables')]")).click();
	  Thread.sleep(1000);

	  String title = driver.getTitle();
	  System.out.println("page title: "+title);

	  WebElement webtable = driver.findElement(By.xpath("//div[@class='web-tables-wrapper']//table"));
	  //Fetch all the rows inside the employee details table using the tr tag and store it in rows list
	  List<WebElement> rows = webtable.findElements(By.tagName("tr"));

	  //Iterate over all the rows
	  for (WebElement row : rows)
	  {
		  //Find all the cols inside the particular row using the td tag
		  List<WebElement> cols = row.findElements(By.tagName("td"));
		  //Iterate over all the columns inside the particular row
		  for (WebElement col : cols)
		  {
			  //Print the cell value
			  System.out.println("Column value: " + col.getText());
		  }
	  }
	  Thread.sleep(2000);
  }
  @BeforeMethod
  @Parameters("url")
  public void beforeMethod(@Optional("https://demoqa.com/") String url) throws InterruptedException {
	  this.url = url;
	  System.setProperty("webdriver.chrome.driver", "C:\\Users\\aksha\\Projects\\drivers\\chromedriver\\chromedriver-win64\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.get(url);
	  driver.manage().window().maximize();
	  Thread.sleep(2000);
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
	  //driver.manage().timeouts().implicitlyWait(8, TimeUnit.SECONDS);		depricated

	  JavascriptExecutor js = (JavascriptExecutor) driver;
	  js.executeScript("document.body.style.zoom='50%'");  // Zoom out to 50%
	  Thread.sleep(2000);


  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
