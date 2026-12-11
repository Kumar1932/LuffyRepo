package SearchModule;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.ObjectRepository.HomePage;
import com.webDriverUtility.WebDriverUtility;

public class ProductSearchTest {
	
	@Test
	public void validSearch() throws IOException
	{
		String b=System.getProperty("browser");
		System.out.println(b);
		String env=System.getProperty("env","qa");
		FileInputStream fis = new FileInputStream("./src/test/resources/"+env+".properties");
		Properties p=new Properties();
		p.load(fis);
		String url=p.getProperty("url");
		String browser=p.getProperty("browser");
		String productName=p.getProperty("productName");
		WebDriver driver;
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver= new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver= new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver= new EdgeDriver();
		}
		else
		{
			driver= new ChromeDriver();
		}
		
		driver.get(url);
		
		//create an object for the POM page which you want to access
		HomePage hp= new HomePage(driver);
		
		// create the obkject of webdriver utility to access the methods
		
		WebDriverUtility wlib=new WebDriverUtility();
		
		//call the method which you want to use
		wlib.waitForElementToLoad(driver, hp.getSearchBox());
		
		//calling the element which we wan t to use
		hp.getSearchBox().sendKeys(productName);
	}

}
