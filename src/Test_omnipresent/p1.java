package Test_omnipresent;

import java.util.Scanner;

public class p1 {
	public static void main(String args[])
	{
		System.out.println("Enter a number");
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("the square root of"+n+" is,"+squareRoot(n));
	}

	public static double squareRoot(int n) //square root
	{
		double t;
		double squareRoot=n/2;
		do
		{
			t=squareRoot;
			squareRoot=(t+(n/t))/2;
		}
		
		while (t-squareRoot)!=0)

		
		return squareRoot;
	}
	

 public static  double cubeRoot(int n) // cube root
 { 
 double i, a=0.00002;
 System.out.println("Enter a number");
 Scanner sc=new Scanner(System.in);
int n1=sc.nextInt();
for(i=1;(i*i*i)<=n1;++i);
for(--i;(i*i*i)<n1;i+=a);
System.out.println("cube root of given number is "+i);
 }


public static void reverse(int n) //to reverse
{
	int n3,r=0;
	System.out.println("Enter a number");
	while(n>0)
	{
		r=r*10+n%10;
		n/=10;
	}
	System.out.println("the reverse of a numner is" +r);
}
}


 
 