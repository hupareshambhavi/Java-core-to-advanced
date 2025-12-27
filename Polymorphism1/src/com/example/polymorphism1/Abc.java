package com.example.polymorphism1;

public class Abc {
	void display() {
		System.out.println("this is default display method");
	}
	void display(int x) {
		System.out.println("Value of x is:"+x);
	}
	void display(int x,int y) {
		System.out.println("Value of x+y is:"+(x+y));
	}
	void display(float z) {
		System.out.println("Value of float z is:"+z);
	}
	

	public static void main(String[] args) {
		Abc a1=new Abc();
		a1.display();
		a1.display(10.0f);
		a1.display(10);
		a1.display(10,20);
	}

}
