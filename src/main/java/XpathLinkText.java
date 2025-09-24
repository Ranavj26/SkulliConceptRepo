import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathLinkText {

	public static void main(String[] args) {
		
		System.setProperty("Webdriver.chrome.driver", "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe");
		WebDriver driver = new ChromeDriver(); //launch chrome
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();	
		
		driver.manage().timeouts().getPageLoadTimeout();
		driver.manage().timeouts().getImplicitWaitTimeout();
		
		driver.get("https://sso.teachable.com/secure/9521/identity/login/otp");  // get title
		driver.findElement(By.xpath("//input[@id= 'email']")).sendKeys("ranavj12@gmail.com");
		
		driver.findElement(By.xpath("//input[@id= 'email']")).clear();
		
		driver.findElement(By.linkText("log in with a password")).click();
		driver.manage().timeouts().getPageLoadTimeout();
		
		driver.findElement(By.xpath("//input[@class='form-input p-v-1-xs p-l-2-xs p-r-4-xs col-12-xs bodyMain']")).sendKeys("123");
		
		driver.findElement(By.cssSelector("//input[@type = \"email\"]")).sendKeys("rana@gmail.com");
		
		
		
		
	}

}
