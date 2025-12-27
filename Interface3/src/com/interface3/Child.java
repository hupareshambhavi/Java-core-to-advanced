package com.interface3;
interface I1{
	default void display() {
		System.out.println("This is implementation in interface itself");
	}
}
public class Child implements I1{

	public static void main(String[] args) {
		I1 a1=new Child();
		a1.display();
		

	}

}
