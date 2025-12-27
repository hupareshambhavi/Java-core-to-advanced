package com.super1;
class Xyz{
	void display() {
		System.out.println("Display method");
	}
}
public class Abc extends Xyz{
	void demo() {
		super.display();
		System.out.println("Demo method");
		
	}
	public static void main(String [] args) {
		Abc a1=new Abc();
		a1.demo();
	}

}
