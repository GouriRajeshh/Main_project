package Project2;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sam4 {

	public WebDriver driver;
	
	@FindBy(xpath = "//h2[text()='More reasons to shop. Here at Samsung']")WebElement page;
	@FindBy(xpath = "//a[@aria-label='Learn more']")WebElement sams;
	
	public Sam4(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}
	
	public void scroll() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0], ScrollIntoview();",page);
	}
	
	public void sam_care() {
		sams.click();
	}
	
	public String title() {
		return driver.getTitle();
		
	}
}
