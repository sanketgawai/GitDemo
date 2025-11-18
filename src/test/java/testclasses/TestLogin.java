package testclasses;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pomclasses.CreateAccount;
import pomclasses.HomePage;
import testComponant.BaseTest;

public class TestLogin extends BaseTest{

	WebDriver driver;
	HomePage homePage;
	CreateAccount createAccount;
	
	@Test(dataProvider="getData")
	//public void checkLogin(String eml,String pas) throws IOException
	public void checkLogin(HashMap<String,String> input) throws IOException
	{
		driver =initializeBrowser();
		openApplcation();
		homePage = new HomePage(driver);
//		homePage.sendEmail("sanket.samtech@gmail.com");
//		homePage.sendPassword("one piece");
		homePage.sendEmail(input.get("email"));
		homePage.sendPassword(input.get("pass"));
		homePage.clickOnLoginButton();
		String errorMessage = homePage.getErrorMessage();
		System.out.println(errorMessage);
	}
	
	@Test
	public void createNewAccount() throws IOException
	{
		driver =initializeBrowser();
		openApplcation();
		homePage = new HomePage(driver);
		homePage.clickOnCreateNewAccount();
		createAccount = new CreateAccount(driver);
//		createAccount.sendFirstName("king of beast");
//		createAccount.sendsurName("kaido");
		createAccount.selectDay(14);
		createAccount.selectMonth(12);
		createAccount.selectYear(1997);
		String createAccountMessage = createAccount.sendNameGenderGmailPass("rornowa","zoror","samtk@gmail.com","546855");
		System.out.println(createAccountMessage);
	}
	
	@DataProvider
	public Object [][] getData()
	{
		//return Object [][] {{"sanket.samtech@gmail.com","one piece"},{"rocks.samtech@gmail.com","nika"}};
		 //return new Object[][] {{"sanket.samtech@gmail.com", "one piece"},{"rocks.samtech@gmail.com", "nika"},{"nika.samtech@gmail.com", "joyboy"}};
		 HashMap<String,String> map1 = new HashMap<String,String>();
		 map1.put("email","sanket.samtech@gmail.com");
		 map1.put("pass","one piece");
		 
		 HashMap<String,String> map2 = new HashMap<String,String>();
		 map2.put("email","rocks.samtech@gmail.com");
		 map2.put("pass","nika");
		 return new Object [][] {{map1},{map2}};
		 
	}
	
}
