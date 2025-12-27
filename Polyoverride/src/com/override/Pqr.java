package com.override;
class Abc{
	void demo() {
		System.out.println("This is parent method");
	}
}
class Xyz extends Abc{
	void demo() {
		System.out.println("This is Child method");
		
	}
}
public class Pqr {

	public static void main(String[] args) {
		//Xyz x1=new Xyz();
		//x1.demo();
		//Abc a1=new Xyz();// Even if we create reference still it will call child method
		//a1.demo();
		Abc y1=new Abc();
		y1.demo();
	
		
		
	}

}
