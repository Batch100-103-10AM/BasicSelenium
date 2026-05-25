package RobotPack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotClass3 {

	public static void main(String[] args) throws InterruptedException, AWTException {
			System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch100_10AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			
			driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
			
			
			driver.findElement(By.name("txtUserName")).sendKeys("selenium");
			driver.findElement(By.name("txtPassword")).sendKeys("cypress");
			driver.findElement(By.name("Submit")).click();
			
			Thread.sleep(2000);
			
			WebElement W = driver.findElement(By.id("pim"));
			
			Actions A = new Actions(driver);
			
			A.moveToElement(driver.findElement(By.id("pim"))).perform();
			
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//*[@id=\"pim\"]/ul/li[2]/a/span")).click(); //add employee click
			
			Thread.sleep(2000);
			
			driver.switchTo().frame(driver.findElement(By.id("rightMenu")));
			
			driver.findElement(By.name("txtEmployeeId")).clear();
			
			Thread.sleep(2000);
			
			driver.findElement(By.name("txtEmployeeId")).sendKeys("7744");
			driver.findElement(By.name("txtEmpLastName")).sendKeys("Tiger");
			driver.findElement(By.name("txtEmpFirstName")).sendKeys("Lion");
			driver.findElement(By.name("txtEmpMiddleName")).sendKeys("Cheetha");
			driver.findElement(By.name("txtEmpNickName")).sendKeys("Cat");
			
			Thread.sleep(2000);
			
			A.moveToElement(driver.findElement(By.id("photofile"))).click().perform();


			Thread.sleep(2000);
			
			//challange1: Copy the Location of the file from desktop:
			
			StringSelection ss = new StringSelection("C:\\My Personal\\Batches\\Batch9AM_107_Playwright\\Images\\Arrays.jpg");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);   //Cntl+C   
			
			Thread.sleep(2000);
			
			//Challange2: Paste (Cntl+V) in the Filename text box in windows popup
			
			Robot R = new Robot();
			
			R.keyPress(KeyEvent.VK_CONTROL);
			R.keyPress(KeyEvent.VK_V);
			R.keyRelease(KeyEvent.VK_CONTROL);
			R.keyRelease(KeyEvent.VK_V);
			
			Thread.sleep(2000);
			
			//Challange3: Hit Enter (Open) to upload file
			
			R.keyPress(KeyEvent.VK_ENTER);
			R.keyRelease(KeyEvent.VK_ENTER);
			
			
			
			
			
			
			
			
			
			
			
			
			

	}

}
