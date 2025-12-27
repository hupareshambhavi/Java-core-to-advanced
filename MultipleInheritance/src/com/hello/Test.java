package com.hello;
class Parent{
	int a=10;
	void display() {
		System.out.println("This is parent class");
	}
}
class Child extends Parent{
	
}
class GrandChild extends Child{
	
}
public class Test {

	public static void main(String[] args) {
		/*GrandChild g1=new GrandChild();
		System.out.println("Value of a is:"+g1.a);
		g1.display();*/
		Child c1=new Child();
		System.out.println("Value of a is:"+c1.a);
		c1.display();
		

	}

}
