package com.example.demo;
class Abc{
	int a=10;
	void demo() {
		System.out.println("This is parent class");
	}
}
class Pqr extends Abc{
	
}
public class Inheritance1 {

	public static void main(String[] args) {
		Pqr p1=new Pqr();
		System.out.println("Value of a is:"+p1.a);
		p1.demo();
				

	}

}
