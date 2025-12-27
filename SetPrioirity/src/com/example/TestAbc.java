package com.example;

public class TestAbc {

	public static void main(String[] args) {
		Abc1 a1=new Abc1();
		a1.setPriority(a1.MAX_PRIORITY);
		Abc2 a2=new Abc2();
		a2.setPriority(2);
		a1.start();
		a2.start();
		

	}

}
