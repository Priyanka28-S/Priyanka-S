//import io.cucumber.java.sl.Ter;
package test;

import org.checkerframework.checker.lock.qual.NewObject;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
public class dataDriven 
{
@DataProvider(name="num")
	public Object[][] getData(){
	
		return new Object[][] {
			{6},
			{11},
			{12}
			
		};
	}
	
@Test(dataProvider="num")
public void FactorialNum(int num) {
	System.out.println("num:");
}
	
	
}