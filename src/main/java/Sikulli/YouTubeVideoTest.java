package Sikulli;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class YouTubeVideoTest {

	public static void main(String[] args) {
		
			System.setProperty("Webdriver.chrome.driver", "C:\\Users\\v-vijensingh\\Downloads\\chrome-win64\\chrome-win64.exe");
					
					WebDriver driver = new ChromeDriver();
					
					driver.manage().window().maximize();
					driver.manage().deleteAllCookies();
					
					driver.manage().timeouts().pageLoadTimeout(40, TimeUnit.SECONDS);
					driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
					
					driver.get("https://www.youtube.com/"); // enter url
					
					Screen s = new Screen();
					
					Pattern pauseimg = new Pattern("YT_pause.png");
					s.wait
					s.click();
					
					
					
					
	}}

