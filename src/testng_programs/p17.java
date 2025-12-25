package testng_programs; //10/01/2022

import org.testng.annotations.Test;

public class p17 {
	@Test(priority=5)
	public void dtest()
	{
		System.out.println("from dtest");
	}
	@Test(priority=5,invocationCount=3)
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

