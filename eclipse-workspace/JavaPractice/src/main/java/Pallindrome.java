package main.java;

public class Pallindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "abccdefdcba";
		
		int lastIndex= str.length()-1;
		boolean isPallindrome=true;
		
		for(int i =0; i<str.length()/2; i++)
		{
			if(str.charAt(i)!=str.charAt(lastIndex))
				isPallindrome=false;
			else
				lastIndex--;
		}
		
		if(isPallindrome==true)
			System.out.println("given string is pallindrome");
		else 
			System.out.println("given string is not pallindrome");
	}

}
