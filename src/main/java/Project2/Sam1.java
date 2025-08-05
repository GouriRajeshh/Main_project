package Project2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sam1 {

	public WebDriver driver;
	
	@FindBy(xpath ="//a[@class='nv00-gnb-v4__l0-menu-link']")WebElement shop;

	public Sam1(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}
	
	public void shopping() {
		shop.click();
	}
	
	public String title() {
		return driver.getTitle();
		
	}
}
