package OpenBrowser;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserClass1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch100_10AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		WebElement U = driver.findElement(By.name("txtUserName"));
						U.sendKeys("selenium");
						
		WebElement P = driver.findElement(By.name("txtPassword"));
						P.sendKeys("cypress");
						
		WebElement S = driver.findElement(By.name("Submit"));
						S.click();
		
		
		
		

	}

}
