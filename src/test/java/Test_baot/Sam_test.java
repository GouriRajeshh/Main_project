package Test_baot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Project2.Sam1;
import Project2.Sam2;
import Project2.Sam3;
import Project2.Sam4;
import Project2.Sam5;
import Project2.Sam6;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Sam_test {

	public WebDriver driver;
	
	@BeforeTest
	public void start() {
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.samsung.com/in/?srsltid=AfmBOooZHkf5E3yG3N9w8PJLGtBNpN8g4eNb166PPQ2Eq4zxGZwM9t81");
	}
	
	@Test(priority = 0)
	public void A() {
	
		Sam1 obj=new Sam1(driver);
		
		obj.shopping();
		
		String actual=obj.title();
		String expected="samsung";
		Assert.assertEquals(actual, expected);
	}
	
	@Test(priority = 1)
	public void B() {
		
		Sam2 obj1=new Sam2(driver);
		
		obj1.mobile();
		obj1.view();
		obj1.galaxyz();
	}
	
	@Test(priority = 2)
	public void C() {
		
		Sam3 obj2=new Sam3(driver);
		
		obj2.accessories();
		obj2.smartphone();
		obj2.galaxy();
		obj2.smartwatch();
	}
	
	@Test(priority = 3)
	public void D() {
		
		Sam4 obj3=new Sam4(driver);
		
		obj3.scroll();
		obj3.sam_care();
		
		String actual=obj3.title();
		String expected="Galaxy";
		Assert.assertEquals(actual, expected);
	}
	
	@Test(priority = 4)
	public void E() {
		
		Sam5 obj4=new Sam5(driver);
		
		obj4.text("Laptop");
		obj4.buying();
		obj4.galaxy();
	}
	
	@Test(priority = 5)
	public void F() {
		
		Sam6 obj5=new Sam6(driver);
		
		obj5.icon();
		obj5.samsung();
		obj5.page();
		obj5.viewall();
	}
	
	@AfterTest
	public void end() {
		
		driver.close();
	}
	
}
