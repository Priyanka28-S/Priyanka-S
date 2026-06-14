package test;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebElement;
public class PageObject {

	
	
	@FindBy(id="number") WebElement wid;
	@FindBy(xpath="//*[text()='Calculate!']") WebElement Cal;
	@FindBy(linkText="About") WebElement abo;
	@FindBy(linkText="Terms and Conditions") WebElement terms;
	@FindBy(linkText="Privacy") WebElement Pri;
}
