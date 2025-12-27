package com.demo.example;

public class AbcClass {

	public static void main(String[] args) {
		Abc a1=new Abc();
		Thread t1=new Thread(a1);
		t1.start();
		Thread t2=new Thread(a1);
		t2.start();
		Abc a2=new Abc();
		Thread t3=new Thread(a2);
		t3.start();

	}

}
