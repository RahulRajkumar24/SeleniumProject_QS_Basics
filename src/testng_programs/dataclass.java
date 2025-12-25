package testng_programs;

import org.testng.annotations.DataProvider;

import graphql.com.google.common.collect.ObjectArrays;

public class dataclass {
	
	@DataProvider
	public Object[][] getactidata()
	{
		Object[][] data=new ObjectArrays[3][2];
		data[0][0]="admin";
		data[0][1]="manager";
		data[1][0]="trainee";
		data[1][1]="trainee";
		data[2][0]="rahul";
		data[2][1]="2406";
		return data;
	}
	@DataProvider
	public Object[][] getfbdata()
	{
		Object[][] data=new ObjectArrays[2][2];
		data[0][0]="admin";
		data[0][1]="manager";
		data[1][0]="trainee";
		data[1][1]="trainee";
		
		
		return data;
		
	}
	@DataProvider
	public Object[][] getflipkartdata()
	{
		Object[][] data=new ObjectArrays[3][2];
		data[0][0]="admin";
		data[0][1]="manager";
		data[1][0]="trainee";
		data[1][1]="trainee";
		data[2][0]="rahul";
		data[2][1]="2406";
		
		return data;
		
	}


}
