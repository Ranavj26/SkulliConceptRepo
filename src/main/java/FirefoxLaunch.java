import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxLaunch {

	public static void main(String[] args) {
		
		// gecko driver for Firefox 

		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://test.pulse.cloud-dev.microsoft/home/report.html?id=2a4f585d-9024-4b21-911b-1fa4711fd51b&origin=copy-link");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.getTitle();
		driver.quit();
	}

}
