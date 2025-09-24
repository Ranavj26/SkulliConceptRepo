import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsRS {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://sso.teachable.com/secure/9521/identity/sign_up/otp");
		driver.findElement(By.id("name")).sendKeys("ranav");
		driver.findElement(By.id("email")).sendKeys("ranavj3@gmail.com");
		driver.findElement(By.id("otp-login-btn")).click();
		System.out.println(driver.findElement(By.cssSelector("a.uni-ml-4.troubleShootBtn")).getText());
		
	}

}
