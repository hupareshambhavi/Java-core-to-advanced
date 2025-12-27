package com.example;

public class TTCClass {

	public static void main(String[] args) {
		Twotimescalling t1=new Twotimescalling();
		t1.start();
		t1.start();//This does implement call twice as thread only implements once in same memory

	}

}
