package com.demoqa;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class excelHandling {
	WebDriver driver;
	String url;

  @Test
  public void f() throws InterruptedException, IOException {
	  driver.findElement(By.xpath("//h5[text()='Forms']")).click();
	  driver.findElement(By.xpath("//span[text()='Practice Form']")).click();
	  Thread.sleep(1000);
	  System.out.println(System.getProperty("java.class.path"));

	  //Path from where the excel file has to be read
	  //String filePath = System.getProperty("user.dir"+"\\Files\\DemoQA_Form.xlsx");
	  String filePath = "C:\\Users\\aksha\\Projects\\Files\\DemoQA_Form.xlsx";
	  
	  //File input stream, which needs the input as the file location
	  FileInputStream file = new FileInputStream(filePath);
	  System.out.println("accessing the excel file.");

	  //Workbook reference of the excel file to access the workbook
	  XSSFWorkbook workbook = new XSSFWorkbook(file);
	  System.out.println("opening the workbook.");

	  //Sheet which needs to be accessed from within the workbook
	  XSSFSheet sheet = workbook.getSheetAt(0);
	  System.out.println("opening the sheet.");

	  //Count the number of rows
	  //int rowCount = sheet.getLastRowNum() - sheet.getFirstRowNum();
	  int rowCount =sheet.getPhysicalNumberOfRows();
	  System.out.println("Row Count: "+rowCount);

	  //Iterate over all the rows present in the excel sheet
	  for(int i=1; i<rowCount;i++)
	  {
		  driver.findElement(By.cssSelector("#firstName")).sendKeys(sheet.getRow(i).getCell(0).getStringCellValue());
		  Thread.sleep(1000);
		  driver.findElement(By.cssSelector("#lastName")).sendKeys(sheet.getRow(i).getCell(1).getStringCellValue());
		  Thread.sleep(1000);
		  driver.findElement(By.cssSelector("#userEmail")).sendKeys(sheet.getRow(i).getCell(2).getStringCellValue());
		  Thread.sleep(1000);
		  
		  String gender = sheet.getRow(i).getCell(3).getStringCellValue();
		  switch(gender) {
		  case "M": driver.findElement(By.cssSelector("#gender-radio-1")).click();break;
		  case "F": driver.findElement(By.cssSelector("#gender-radio-2")).click();break;
		  }
		  
		  driver.findElement(By.cssSelector("#userNumber")).sendKeys(sheet.getRow(i).getCell(4).getStringCellValue());
		  Thread.sleep(1000);
		  driver.findElement(By.cssSelector("#subjectsInput")).sendKeys(sheet.getRow(i).getCell(5).getStringCellValue());
		  Thread.sleep(1000);
		  driver.findElement(By.cssSelector("#currentAddress")).sendKeys(sheet.getRow(i).getCell(6).getStringCellValue());
		  Thread.sleep(1000);
		  driver.findElement(By.cssSelector("#submit")).click();
		  Thread.sleep(1000);
		  
		  Actions action = new Actions(driver);
		  action.sendKeys(Keys.ESCAPE).perform();
		  driver.navigate().refresh();
		  Thread.sleep(3000);
		  
		  JavascriptExecutor js = (JavascriptExecutor)driver;
		  js.executeScript("document.body.style.zoom='50%'");
		  Thread.sleep(1500);
		  
		  Row row = sheet.getRow(i);
		  Cell cell = row.createCell(7);
		  cell.setCellValue("DONE");
		  
	  }
	  FileOutputStream fileWrite = new FileOutputStream(filePath);
	  workbook.write(fileWrite);
	  workbook.close();
	  
	  System.out.println("Akshay");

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
