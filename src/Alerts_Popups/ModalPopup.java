package Alerts_Popups;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ModalPopup {

	public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch100_10AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Model Popup.html");
					
			
			Thread.sleep(2000);
			
			driver.findElement(By.id("Modal")).click();
			
			Thread.sleep(2000);
			
			driver.switchTo().activeElement();
			
			Thread.sleep(2000);
			
			driver.findElement(By.className("close")).click();
			
			
			
			
			
			

	}

}
