package main.java;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FindDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str= "abhhhasstttuopeeejjahxt";
//		Set<Character> str2= new HashSet();
//		
//
//		for(int i=0; i<str.length();i++)
//		{
//			str2.add(str.charAt(i));
//		}
//
//		if(str.length()!=str2.size())
//			System.out.println("Duplicate founds");
//		
//		for(Character c: str2)
//		{
//			int count=0;
//			for(int i=0; i<str.length()-1;i++)
//			{
//				if(c==str.charAt(i))
//					count++;
//			}
//			System.out.println(c+"->"+count);
//				
//		}
//		
		//using map
		
		Map<Character,Integer> map = new HashMap<>();
		
		for(int x=0;x<str.length();x++)
		{
			int count=0;
			char c= str.charAt(x);
			for(int y=0;y<str.length();y++)
			{
				if(c==str.charAt(y))
					count++;
			}
			map.put(c,count);
		}

		for(Map.Entry<Character,Integer> mp:map.entrySet())
		{
			System.out.println(mp.getKey()+"->"+mp.getValue());
		}
	}

}
