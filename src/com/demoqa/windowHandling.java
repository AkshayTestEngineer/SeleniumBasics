package com.demoqa;

import java.time.Duration;
import java.util.Calendar;
import java.util.List;
import java.util.Set;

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

public class windowHandling {

	WebDriver driver;
	String url;

  @Test
  public void f() throws InterruptedException {
	  String title = driver.getTitle();
	  System.out.println("Title of the web page is: "+title);
	  System.out.println("pehchan kon?? "+Calendar.getInstance().getTime().getTime()); //gives time in miliseconds since epoch/unix time stamp

	  driver.findElement(By.xpath("(//div[@class='card mt-4 top-card']//div[@class='avatar mx-auto white'])[1]")).click();
	  Thread.sleep(1000);

	  driver.findElement(By.xpath("//li[@id='item-5']//span[contains(text(),'Links')]")).click();
	  Thread.sleep(1000);

	  WebElement section = driver.findElement(By.id("linkWrapper"));
	  List<WebElement> links = section.findElements(By.tagName("a"));
	  int linksCount = links.size();
	  System.out.println("Total number of links present on page are: "+linksCount);

	  for(WebElement link:links)
	  {
		  System.out.println(link.toString().substring(0,50));
	  }

	  driver.findElement(By.cssSelector("#simpleLink")).click();
	  JavascriptExecutor js = (JavascriptExecutor)driver;
	  js.executeScript("document.body.style.zoom='50%'");

	// Fetch the number of opened windows
	  Set<String> windowTabs = driver.getWindowHandles();
	  System.out.println("Total number of tabs opened: "+windowTabs.size());
	  Thread.sleep(3000);

	  for(String tab : windowTabs)
	  {
		  String BefpgUrl= driver.getCurrentUrl();
		  System.out.println("URL of the page is: "+BefpgUrl);
		  driver.switchTo().window(tab);
		  driver.findElement(By.xpath("//div[@class='card-body']/h5[text()='Forms']")).click();
		  Thread.sleep(2000);
		  String AfpgUrl= driver.getCurrentUrl();
		  System.out.println("URL of the page is: "+AfpgUrl);
	  }


	  String parentWindow = driver.getWindowHandle();
	  System.out.println("parent Tab's ID is: "+parentWindow);


  }
  @BeforeMethod
  @Parameters("url")
  public void beforeMethod(@Optional("https://demoqa.com/") String url) {
	  this.url = url;
	  System.setProperty("webdriver.chrome.driver", "C:\\Users\\aksha\\Projects\\drivers\\chromedriver\\chromedriver-win64\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get(url);
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
	  JavascriptExecutor js = (JavascriptExecutor)driver;
	  js.executeScript("document.body.style.zoom='50%'");
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
