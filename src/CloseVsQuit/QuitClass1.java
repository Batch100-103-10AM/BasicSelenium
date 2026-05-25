package CloseVsQuit;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class QuitClass1 {

	public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch100_10AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
			
			
			driver.findElement(By.name("txtUserName")).sendKeys("selenium");
			driver.findElement(By.name("txtPassword")).sendKeys("cypress");
			driver.findElement(By.name("Submit")).click();
			
			System.out.println("After Login Title Parent Title is : " +driver.getTitle());
			
			Thread.sleep(2000);
			
			WebElement W = driver.findElement(By.id("help"));
			
			Actions A = new Actions(driver);
			
			A.moveToElement(W).perform();
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//*[@id=\"help\"]/ul/li[1]/a/span")).click();  //clicked on helpcontent
			
			Thread.sleep(6000);
			
			Set<String> allwins = driver.getWindowHandles();  //windows are not in order
						
			System.out.println("Opened Windows are : " +allwins.size());
			
			ArrayList<String> keepingorder = new ArrayList(allwins);  //windows are in order
			
			driver.switchTo().window(keepingorder.get(1)) ;    //now driver is in child
			
			System.out.println("After proper program Help Contens Title is : " +driver.getTitle());
			
			Thread.sleep(2000);
			
			driver.switchTo().window(keepingorder.get(0)) ;    //now driver moves to parent window
			
			Thread.sleep(2000);
			
			driver.switchTo().window(keepingorder.get(1)) ;    //now driver moves to child window
			
			Thread.sleep(2000);
			
			driver.switchTo().window(keepingorder.get(0)) ;    //now driver moves to parent window
			
			Thread.sleep(4000);
			
			//driver.close();  //closes the current active window
			
			driver.quit(); //closes all windows
			
			
			
			
			
			

	}

}
