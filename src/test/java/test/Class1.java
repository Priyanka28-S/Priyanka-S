package test;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Class1 extends BaseClass{


    PageObject obj;
	@Test(dataProvider = "num", dataProviderClass = dataDriven.class)
	public void steps(int num) {

		PageObject obj= PageFactory.initElements(getDriver(), PageObject.class);
		Assert.assertTrue(obj.wid.isDisplayed());
	obj.wid.sendKeys(String.valueOf(num));
	
	Assert.assertTrue(obj.Cal.isEnabled());
	obj.Cal.click();
	
	obj.abo.isDisplayed();
	obj.abo.click();
	getDriver().navigate().back();
	
	obj.terms.isDisplayed();
	obj.terms.click();
	getDriver().navigate().back();
	
	obj.Pri.isDisplayed();
	getDriver().navigate().back();
}}