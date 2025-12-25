package testng_programs; //10/01/2022

import org.testng.annotations.Test;

public class p16 {
	@Test(priority=-3)
	public void dtest()
	{
		System.out.println("from dtest");
	}
	@Test
	public void atest()
	{
		System.out.println("from dtest");
	}
	@Test(priority=2)
	public void ctest()
	{
		System.out.println("from dtest");
	}

}
