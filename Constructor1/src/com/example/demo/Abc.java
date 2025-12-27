package com.example.demo;

public class Abc {
	Abc(){
		System.out.println("This is default constructor");
		int a=10;
		System.out.println("Value of a is:"+a);
		
	}
	/*Abc(int a){
		System.out .println("Parameterised Single int value is"+a);
	}
	Abc(float b){
		System.out .println("Parameterised Single float value is"+b);
	}
	Abc(int c,String d ){
		System.out .println("Parameterised c value is"+c);
		System.out .println("Parameterised d String  is"+d);
	}
	*/
	Abc(Abc b){
		System.out.println("This is copy constructor");
	}

	public static void main(String[] args) {
		Abc a1=new Abc();
		/*a1=new Abc(10);
		a1=new Abc(10.0f);
		a1=new Abc(2,"Ram");*/
		Abc a2=new Abc(a1);
	

	}

}
