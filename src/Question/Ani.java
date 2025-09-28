package Question;

import java.math.BigInteger;

public class Ani 
{
//	public boolean palindrome()
//	{
//		String name="nayan";
//		int left=0;
//		int right=1;
//		
//		while(left<right)
//		{
//			if(name.charAt(left) < name.charAt(right))
//		}
//		
//		return name;
//	}
	
	
	public static int add(int n)
	{
		int sum=0;
		for(int i=1; i<=n; i++)
		{
			sum+=(i*i);
			
		}
		return sum;
	}

//-----------------------------------------------------------------------------------------------------------------------------------
	
	private static boolean initialized = false;

	    public static void myStaticMethod() {
	        if (!initialized) {
	            System.out.println("Runs once like a static block!");
	            initialized = true;
	        }
	        System.out.println("Other static method logic...");
	    }
	

	public static void main(String[] args) 
	{
		int ad=2;
		System.out.println(add(ad));
		
		
		
//		
//		int n=50 ;
//		BigInteger firstN=BigInteger.ZERO;
//		BigInteger secondN=BigInteger.ONE;
//		
//		for(int i=0; i<n; i++ )
//		{
//			System.out.println(firstN);
//			
//		BigInteger nextTerm = firstN.add(secondN);
//					firstN = secondN;
//			secondN = nextTerm;
//		}
//		
		
		
		
		
		
		
//	String X="Aashish";
//	
//	StringBuilder rev=new StringBuilder(X);
//	
//	rev.reverse();
//	
//	System.out.println("Original:"+ X);
//	System.out.println("Reverse:"+ rev);
	
	
//	int num=50000;
//	BigInteger x= num+num;
//	
//	System.out.println(x);
	
	
		
		
		

		   {
		        myStaticMethod(); // First time → prints both lines
		        myStaticMethod(); // Second time → prints only second line
		    }
		
		
		
	
		
	}
	
	
	
	

}
