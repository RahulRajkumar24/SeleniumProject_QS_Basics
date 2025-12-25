	package testng_programs; //10/01/2022

	import org.testng.Assert;
import org.testng.annotations.Test;

	public class p18 {
		@Test
		public void loginscript()
		{
			System.out.println("from loginscript");
		}
		@Test(dependsOnMethods= {"loginscript"}) //here string[] means array
		public void userscript()
		{
			Assert.fail();
			System.out.println("from users script");
		}
		@Test(dependsOnMethods= {"loginscript"})
		public void reportscript()
		{
			System.out.println("from reports script");
		}
		@Test(dependsOnMethods= {"loginscript","usersscript"})
		public void adduserscript()
		{
			System.out.println("from add user script");
		}
	}


