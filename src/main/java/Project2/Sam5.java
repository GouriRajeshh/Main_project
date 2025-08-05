package Project2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sam5 {

	public WebDriver driver;
	
	@FindBy(xpath = "//input[@name='search']")WebElement search;
	@FindBy(xpath = "//a[text()='Buy now']")WebElement buy;
	@FindBy(xpath = "//span[text()='Galaxy Book5 360']")WebElement galxy;
	
	public Sam5(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}
	
	public void text(String text) {
		search.submit();
	}
	
	public void buying() {
		buy.click();
	}
	
	public void galaxy() {
		galxy.click();
	}
}
