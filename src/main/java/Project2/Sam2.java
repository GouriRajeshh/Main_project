package Project2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sam2 {

	public WebDriver driver;
	
	@FindBy(xpath = "//span[text()='Mobile']")WebElement phone;
	@FindBy(xpath = "//a[@aria-label='Galaxy Z Go to View all']")WebElement viewall;
	@FindBy(xpath = "//p[text()='Galaxy Z']")WebElement gala;
	
	public Sam2(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}
	
	public void mobile() {
		phone.click();
	}
	
	public void view() {
		viewall.click();
	}
	
	public void galaxyz() {
		gala.click();
	}
	
}
