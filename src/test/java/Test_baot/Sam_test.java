package Test_baot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sam_test {

	public WebDriver driver;
	
	@BeforeTest
	public void start() {
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://www.samsung.com/in/?srsltid=AfmBOooZHkf5E3yG3N9w8PJLGtBNpN8g4eNb166PPQ2Eq4zxGZwM9t81");
	}
}
