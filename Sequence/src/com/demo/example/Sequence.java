package com.demo.example;

public class Sequence {
	Sequence(){
		System.out.println("This is constructor");
	}
	static {
		System.out.println("This is static block");
	}
	{
		System.out.println("This is non-static block");
		
	}
	static void hello() {
		System.out.println("This is static method");
	}
	void display() {
		System.out.println("This is non-static method");
	}
	

	public static void main(String[] args) {
		Sequence s1=new Sequence();
		Sequence.hello();
		s1.display();
		

	}

}
//Static block executes on entry point i.e public static void main and it gets called
//non-static block execute on object creation i.e Sequence s1 this s1 calls non-static block
//static method will call on Sequence.hello()
//Non-static method will call on s1.display()
// and then anything written in main block
//Sequence s1=new Sequence() here non static block will get executed at s1 and then constructor will be
//called at Sequence()