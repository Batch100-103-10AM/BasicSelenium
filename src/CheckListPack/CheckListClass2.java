package CheckListPack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CheckListClass2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\My Personal\\Batches\\Batch100_10AM_Automation\\SeleniumSoftwares\\chromedriver\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		driver.get("C:\\My Personal\\Batches\\Selenium Elements\\Country Name.Htm");
		
		WebElement CL = driver.findElement(By.id("CheckList"));
		
		List<WebElement> allcnts = CL.findElements(By.tagName("option"));
		
		System.out.println("The Number of Countries : " +allcnts.size());
		
		Thread.sleep(2000);
		
		Select S = new Select(CL);
		
		S.selectByIndex(124);
		S.selectByVisibleText(" Saudi Arabia");
		S.selectByIndex(19);
		S.selectByVisibleText(" Nigeria");
		
		
		
		
		
		
		
		

	}

}
