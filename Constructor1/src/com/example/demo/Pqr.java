package com.example.demo;

class Pqr {
	/*Pqr()
	{
		System.out.println("This is explicit constructor");
	}
	public Pqr() {
		System.out.println("This is explicit public constructor");
	}*/
	private Pqr() {
		System.out.println("This is explicit private constructor");
	}
	
	void Pqr() {
		System.out.println("This is method");
	}

	public static void main(String[] args) {
		Pqr p1=new Pqr();
		p1.Pqr();
		

	}

}
