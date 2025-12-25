package testng_programs;

import org.testng.annotations.Test;

public class p15 {
	@Test(priority=3)
	public void dtest()
	{
		System.out.println("from dtest");
	}
	@Test(priority=1)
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
