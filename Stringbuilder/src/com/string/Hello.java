package com.string;

public class Hello {

	public static void main(String[] args) {
		//String s=new String("Seed");
		String s="Seed";
		String s1="Seed";
		//String s1=new String("Seed");
		StringBuilder sbb=new StringBuilder("Hello");
		StringBuilder sbb1=new StringBuilder("Hello");
		//sbb.append("World");
		System.out.println(sbb.charAt(3));
		System.out.println(sbb);
		System.out.println(sbb.length());
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		System.out.println(sbb.reverse());
		System.out.println(sbb==sbb1);
		System.out.println(sbb.equals(sbb1));
		System.out.println(sbb.hashCode());
		System.out.println(sbb1.hashCode());
		
	

	}

}
