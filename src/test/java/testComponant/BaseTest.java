package testComponant;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
//facebook
	WebDriver driver;
	//String browserName ="chrome";
	public WebDriver initializeBrowser() throws IOException
	{
		Properties prop = new Properties();
		File file = new File(System.getProperty("user.dir")+"\\src\\main\\java\\resource\\GlobalData.properties");
		FileInputStream fis = new FileInputStream(file);
		prop.load(fis);
		if(prop.getProperty("browserName").equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		else if(prop.getProperty("browserName").equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		else if(prop.getProperty("browserName").equalsIgnoreCase("firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}
			
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
	

	public void openApplcation()
	{
		driver.get("https://www.facebook.com/");
	}
	
//	@AfterTest
//	public void closeTheBrowser()
//	{
//		driver.close();
//	}
}
