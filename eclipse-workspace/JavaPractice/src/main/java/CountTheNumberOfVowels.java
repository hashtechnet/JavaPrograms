package main.java;

public class CountTheNumberOfVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str= "abcdeaafijoljkji";
		int count=0;
		for(int i=0; i<str.length();i++)
		{
			char temp=str.charAt(i);
			if(temp=='i' || temp=='a' || temp=='e' || temp=='o' || temp=='u' )
				count++;
		}
		
		System.out.print(count);
	}

}
