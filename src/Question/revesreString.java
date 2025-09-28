package Question;

public class revesreString 
{
	public static void main(String[]args)
	{
		String name="aashishgavit29@gmail.com";
		
		String lettersOnly=name.replaceAll("[^a-z A-Z]","");
		
		StringBuffer rv=new StringBuffer(lettersOnly);
		
		
		rv.reverse();
		
		String result=rv.toString();
		
		System.out.println("Orignal:"+name);
		System.out.println("Reverse:"+rv);
		
	}

}
