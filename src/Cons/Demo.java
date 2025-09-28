package Cons;

import java.util.Scanner;

public class Demo 
{
//	public static void main(String[] args)
//	{
//		ParaCon f=new ParaCon("Mumbai", "Pune");
//		System.out.println(f.city+ " " + f.Name);
//		f.getdetails();
//	}
	
	
	
	
	public static void main(String[] args) 
	{
		Cal n=new Cal();
		Scanner s=new Scanner(System.in);
		System.out.println("Enter first value");
		int a=s.nextInt();
		System.out.println("Enter Second Value");
		int b=s.nextInt();
		System.out.println(a+b);
				
	}

}
