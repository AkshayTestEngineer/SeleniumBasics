package com.automationExercise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Login_TestNGAnnotations {
	WebDriver driver;
	
	@DataProvider
	public Object[][] getData(){
		Object[][] data = new Object[4][2];
		data[0][0] = "akshay@example.com";
		data[0][1] = "Akshay@123";
		
		data[1][0] = "akshay@example.com";
		data[1][1] = "Akshay@7464";
		
		data[2][0] = "akshay@gmail.com";
		data[2][1] = "Akshay@123";
		
		data[3][0] = "akshay@exam.com";
		data[3][1] = "Akshay@123";
		return data;
	}
	
	@BeforeClass
	public void navigateToSignUpPage() throws InterruptedException
	{
		driver.findElement(By.xpath("//a[contains(text(),' Signup / Login')]")).click();
		Thread.sleep(2000);
	}
	
	@Test(dataProvider="getData")
	public void f(String email, String pass) throws InterruptedException {
		//Code to Login to the application
		WebElement Email = driver.findElement(By.xpath("//div[@class='login-form']//input[@name='email']"));
		Email.clear(); Email.sendKeys(email);
		WebElement Pass = driver.findElement(By.xpath("//div[@class='login-form']//input[@name='password']"));
		Pass.clear(); Pass.sendKeys(pass);
		driver.findElement(By.xpath("//div[@class='login-form']//button[contains(text(),'Login')]")).click();
		
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),' Logout')]")));
			System.out.println("Login Successfull with: "+email+" & "+pass);
			//Thread.sleep(2000);
			driver.findElement(By.xpath("//a[contains(text(),' Logout')]")).click();
		}
		catch(Exception e)
		{
			System.out.println("Login Failed due to "+email+" & "+pass);
		}
	}
	
	@BeforeTest
	@Parameters({"browsername", "url"})
	public void beforeTest(@Optional("Chrome") String browsername,
	                       @Optional("https://automationexercise.com/") String url) {
	    System.out.println("Browser selected: " + browsername);
	    switch(browsername) {
	        case "Edge":
	            System.setProperty("webdriver.edge.driver", "C:\\Users\\aksha\\Projects\\drivers\\edgedriver\\msedgedriver.exe");
	            driver = new EdgeDriver();
	            break;
	        case "Chrome":
	            System.setProperty("webdriver.chrome.driver", "C:\\Users\\aksha\\Projects\\drivers\\chromedriver\\chromedriver-win64\\chromedriver.exe");
	            driver = new ChromeDriver();
	            break;
	        // add Firefox, IE as needed
	    }
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    driver.get(url);
	}


	@AfterSuite
	public void afterSuite() {
		if(driver!=null) {
			driver.quit();
		}
	}

}
