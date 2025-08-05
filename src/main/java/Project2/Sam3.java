package Project2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Sam3 {

	public WebDriver driver;
	
	@FindBy(xpath = "//span[text()='Accessories']")WebElement acce;
	@FindBy(xpath = "//span[text()='Galaxy Smartphone Accessories']")WebElement smart;
	@FindBy(xpath = "//span[text()='Galaxy Accessories']")WebElement galxy;
	@FindBy(xpath = "//span[text()='Galaxy Watch']")WebElement watch;
	
	public Sam3(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}

	public void accessories() {
		Actions act=new Actions(driver);
		act.moveToElement(acce);
	}
	
	public void smartphone() {
		smart.click();
	}
	
	public void galaxy() {
		galxy.click();
	}
	
	public void smartwatch() {
		watch.click();
	}
}
