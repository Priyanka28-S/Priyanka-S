package test;
import static org.testng.Assert.assertTrue;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
@Test
public class Class2 extends BaseClass{
//public ChromeDriver driver;
	//Verify the Placeholder in Textbox is = 'Enter an integer'
@Test(dataProvider="num", dataProviderClass = dataDriven.class)

public   void PlaceHolder(String expectedPlaceholder) {
String expectedPlaceholder1= getDriver().findElement(By.id("number")).getAttribute("placeholder");
Assert.assertEquals(expectedPlaceholder1, expectedPlaceholder);



//Verify Title

//public void Title(String title) {
String title =getDriver().getTitle();
assertTrue(title.contains("Factorial"));

//AssertTrue(Title.contains(text));
	
	// Verify URL
String url = getDriver().getCurrentUrl();
Assert.assertTrue(url.contains("https"));
}

}