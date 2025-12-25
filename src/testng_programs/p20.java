package testng_programs; //10/01/2022

import org.testng.Reporter;
import org.testng.annotations.Test;

public class p20 {
	@Test
	public void script1()
	{
		System.out.println("script1");
	}
	@Test
	public void script2()
	{
		Reporter.log("script2", true);
	}
	@Test
	public void script3()
	{
		Reporter.log("script3", false);
	}
}
