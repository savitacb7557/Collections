package com.tcs.training.coll.sets;

public class WorkOnHashCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="anil";
		String s2= "lina";
		
		boolean result = s1.equals(s2);
		System.out.println(result);// Checks if s1 and s2 have the same content,Returns true if both strings have the same sequence of characters.
		result = s1.hashCode()== s2.hashCode();
		System.out.println(result);//// Checks if their hash codes are equal
		
		byte bytes[] = s1.getBytes();
		int h1=1;
		for(byte b : bytes) {
			h1*=b*32;			
		}
		
		byte bytes2[] = s2.getBytes();
		int h2=1;
		for(byte b:bytes2) {
			h2*=b*32;
		}
		boolean resultIs=h1==h2;
		System.out.println("is h1==h2 ?"+resultIs);
		

	}

}
