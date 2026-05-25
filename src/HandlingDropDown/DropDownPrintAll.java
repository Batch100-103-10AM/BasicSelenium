package HandlingDropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownPrintAll {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch100_10AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.name("txtUserName")).sendKeys("selenium");
		driver.findElement(By.name("txtPassword")).sendKeys("cypress");
		driver.findElement(By.name("Submit")).click();
		
		driver.switchTo().frame(driver.findElement(By.id("rightMenu")));  //moved to the frame based on WebElement
		
		WebElement DD = driver.findElement(By.id("loc_code"));   //Drop down webelement
		
		
		List<WebElement> alldds = DD.findElements(By.tagName("option"));  //drop down elements
		
		
		System.out.println("The Number of Drop Down elements are : " +alldds.size());
		
		for(int h = 0 ; h < alldds.size() ; h++)
		{
		
		System.out.println(alldds.get(h).getText());
		}
		

	}

}
