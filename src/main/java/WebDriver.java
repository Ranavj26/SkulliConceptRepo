import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://test.pulse.cloud-dev.microsoft/home/report.html?id=2a4f585d-9024-4b21-911b-1fa4711fd51b&origin=copy-link");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.getTitle();
		driver.quit();
		

	}

}
