package org.aol.testbase;

public class Test 
{
	public static void main(String[] args) 
	{
		String s1 = "Nilesh";
		String s2 = "Dashpute";
		
		s1 = s1+s2;
		System.out.println(s1);
		s2 = s1.substring(0, s1.length()-s2.length());
		System.out.println(s2);
		
		s1= s1.substring(5);
		System.out.println(s1);
	}
}
