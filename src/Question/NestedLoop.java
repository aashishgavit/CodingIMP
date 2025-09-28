package Question;

public class NestedLoop 
{
	//NestedLoop means It include one loop inside another Loop - for common Multi Diamational Data
	
	
	//...1 for Sequence order only for-loop
	/*
	 * public static void main(String[] args) { for(int i=1; i<=5; i++) {
	 * System.out.println(i); }
	 * 
	 * }
	 */
	
	
	
	//...2 for Nested-for Loop
	public static void main(String[] args)
	{
		for(int i=1; i<=5; i++)
		{
			for(int j=i; j<=5; j++)
			{
				System.out.print(" *");
			}
			System.out.println("  ");
		}
		
	}

}
