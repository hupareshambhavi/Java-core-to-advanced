package com.abstract2;

public abstract class Parent implements I1,I2{
	static void add() {
		int c;
		c=a+b;
		System.out.println("Value of addition is:"+c);
		
	}
	static void sub() {
		int c;
		c=a-b;
		System.out.println("Value of subtraction is:"+c);
		
	}
	public abstract void multi();
	public abstract void div();
	

}
