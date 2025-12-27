package com.demo;

public class Demo {

	public static void main(String[] args) {
		Integer i1=new Integer(10);//Wrapper to primitive unboxing
		int x=(int)i1;
		System.out.println(x);
		
		int y=50;//Primitive to Wrapper Boxing
		Integer i2=y;
		System.out.println(i2);

	}

}
