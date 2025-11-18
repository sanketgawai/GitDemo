package testclasses;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Temp {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("samtech@gmail.com");
		
		WebElement pass = driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys("one piece");
		
		WebElement loginButton = driver.findElement(By.xpath("//button[text()='Log in']"));
		wait.until(ExpectedConditions.elementToBeClickable(loginButton));
		loginButton.click();
		
		WebElement errorMessage = driver.findElement(By.xpath("//*[@id='loginform']/div[2]/div[2]/text()"));
		wait.until(ExpectedConditions.visibilityOf(errorMessage));
		System.out.println(errorMessage);
		
		
		
	}
}
