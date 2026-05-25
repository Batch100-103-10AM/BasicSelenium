package Alerts_Popups;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertsClass1 {

	public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch100_10AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Alert Message.html");
					
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("/html/body/button")).click();
			
			Thread.sleep(2000);
			
			Alert K = driver.switchTo().alert();
			
			Thread.sleep(2000);
			
			System.out.println(K.getText());	
			
			K.accept();  //press on OK

			
			//K.dismiss();  //press on Cancel
			
			
			
			
			
			

	}

}
