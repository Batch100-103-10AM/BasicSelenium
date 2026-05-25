package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseDoubleClickClass1 {

	public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch100_10AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Doubleclick.html");
			
			
			
			Thread.sleep(2000);
			
			WebElement W = driver.findElement(By.id("demo"));
			
			Actions A = new Actions(driver);
			
			A.doubleClick(W).perform();
			
			
			
			
			
			
			
			

	}

}
