package main.java;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			String str = "abcdef";
			String revString="";
			for(int i=str.length()-1; i>=0;i--)
			{
				revString=revString+str.charAt(i);
			}
			System.out.println(revString);
			
			StringBuilder str3= new StringBuilder(str);
					str3.reverse();
			System.out.println(str3);
	}

}
