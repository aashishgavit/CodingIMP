package Question;

public class ReverseString 
{
	
	//String n="hello";
	
	
	public static boolean palindrome() 
	{
		String name="nayan";
		int left=0;
		int right=name.length()-1;
		
		while(left<right) 
		{
			if(name.charAt(left)!=name.charAt(right)) return false;
			left++;
			right--;
		}
		return true;
	}
	
	public static void main(String[] args) 
	{
//		
//	
		
		
		System.out.print(palindrome());
		
}
	}
		
		
	
	
