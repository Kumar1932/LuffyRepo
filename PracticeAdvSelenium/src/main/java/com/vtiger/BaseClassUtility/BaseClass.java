//package com.vtiger.BaseClassUtility;
//
//import java.io.IOException;
//
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterSuite;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.BeforeSuite;
//
//import com.ObjectRepository.HomePage;
//
//
//public class BaseClass {
////	public WebDriver driver = null;
////	public DatabaseUtility dlib = new DatabaseUtility();
////	public FileUtility flib= new FileUtility();
////	public WebDrivirUtility wlib = new WebDrivirUtility();
////	public ExcelUtility elib = new ExcelUtility();
//	
//	@BeforeSuite
//	public void configBS()
//	{
//		//dlib.getDbconnection();
//		System.out.println("------- Connected to Databse --------");
//	}
//	
//	@BeforeClass
//	public void configBC() throws IOException
//	{
//		String browser= flib.getDataFromPropertiesFile("browser");
//		String url= flib.getDataFromPropertiesFile("url");
//		if(browser.equalsIgnoreCase("chrome"))
//		{
//			driver= new ChromeDriver();
//		}
//		else if(browser.equalsIgnoreCase("firefox")) {
//			driver= new FirefoxDriver();
//		}
//		else if(browser.equalsIgnoreCase("edge")) {
//			driver= new EdgeDriver();
//		}
//		else {
//			driver= new ChromeDriver();
//		}
//		UtilityClassObject.setDriver(driver);
//		UtilityClassObject.getDriver().get(url);
//		System.out.println("-------- launched and navigated to app ---------");
//	}
//	
//	@BeforeMethod
//	public void configBM() throws IOException
//	{
//		String username= flib.getDataFromPropertiesFile("username");
//		String password= flib.getDataFromPropertiesFile("password");
//		LoginPage lp = new LoginPage(driver);
//		lp.loginToApp(driver, username, password);
//		System.out.println("-------- logged in to application --------");
//	}
//	
//	@AfterMethod
//	public void configAM()
//	{
//		HomePage hp = new HomePage(driver);
//		hp.logout();
//	}
//	
//	@AfterClass
//	public void configAC()
//	{
//		driver.quit();
//		System.out.println("------ close the browser -------");
//	}
//	
//	@AfterSuite
//	public void configAS()
//	{
//		//dlib.closeDbConnection();
//		System.out.println("------- Disconnect from databse ---------");
//	}
//}
