package main.java;

public class SwapStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String fname="Pankaj";
		String lname="kumar";
		System.out.println("First Name:"+fname);
		System.out.println("Second Name:"+lname);
		fname=fname+lname;
		lname=fname.substring(0,fname.length()-lname.length());
		fname=fname.substring(lname.length());
		System.out.println("First Name:"+fname);
		System.out.println("Second Name:"+lname);

	}

}
