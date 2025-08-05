package Project2;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sam6 {

	public WebDriver driver;
	
	@FindBy(xpath = "//a[@aria-label='Samsung']")WebElement symbol;
	@FindBy(xpath = "//a[@aria-label='Samsung']")WebElement sams;
	@FindBy(xpath = "//p[text()='2025 AI TVs']")WebElement scroll;
	@FindBy(xpath = "//a[@aria-label='View all']")WebElement view;
	
	public Sam6(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}
	
	public boolean icon() {
		return symbol.isDisplayed();	
	}
	
	public void samsung() {
		sams.click();
	}
	
	public void page() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0], ScrollIntoview();",scroll);	
	}
	
	public void viewall() {
		view.click();
	}
}
