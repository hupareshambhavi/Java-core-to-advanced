package com.ass5;
interface I1{
	public void display();
}
class Parent{
	void getdata() {
		System.out.println("This is getdata method in class");
	}
}
public class Ass5 extends Parent implements I1 {
	public void display() {
		System.out.println("This is display method in interface");
		
	}

	public static void main(String[] args) {
		Ass5 a1=new Ass5();
		a1.display();
		a1.getdata();
	}

}
