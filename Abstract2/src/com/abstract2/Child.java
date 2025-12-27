package com.abstract2;

public class Child extends Parent{
	public void multi() {
		int c;
		c=a*b;
		System.out.println("Value of multiplication is:"+c);
	}
	public void div() {
		int c;
		c=a/b;
		System.out.println("Value of division is:"+c);
	}

	public static void main(String[] args) {
		Child c1=new Child();
		Child.add();
		Child.sub();
		c1.multi();
		c1.div();
		

	}

}
