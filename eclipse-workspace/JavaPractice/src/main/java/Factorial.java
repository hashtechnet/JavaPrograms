package main.java;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 6;
		int factorial = 1;
		
		while(number>0)
		{
			factorial=factorial*number;
			number--;
		}
		
		System.out.print(factorial);
	}

}
