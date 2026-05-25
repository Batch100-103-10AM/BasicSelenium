package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseRightClickClass1 {

	public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch100_10AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
			
			
			driver.findElement(By.name("txtUserName")).sendKeys("selenium");
			driver.findElement(By.name("txtPassword")).sendKeys("cypress");
			driver.findElement(By.name("Submit")).click();
			
			Thread.sleep(2000);
			
			WebElement W = driver.findElement(By.linkText("Change Password"));
			
			Actions A = new Actions(driver);
			
			A.contextClick(W).perform();
			
			
			
			
			
			
			
			

	}

}
