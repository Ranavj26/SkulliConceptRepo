package HCLAssignment;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment3_2 {

	public static void main(String[] args) throws InterruptedException {
System.setProperty("Webdriver.chrome.driver", "C:\\Users\\v-vijensingh\\Downloads\\chrome-win64\\chrome-win64.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.manage().timeouts().pageLoadTimeout(40, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.navigate().to(" https://testautomationpractice.blogspot.com/");
		Thread.sleep(1000);
		WebElement name = driver.findElement(By.xpath("//input[@id = \"name\"]"));
		Actions act = new Actions(driver);
		act.moveToElement(name).doubleClick().sendKeys("Vijendra Singh").build().perform();
		act.keyDown(Keys.TAB).build().perform();
		act.sendKeys("vijendra-singh@hcltech.com").build().perform();
		

	}

}
