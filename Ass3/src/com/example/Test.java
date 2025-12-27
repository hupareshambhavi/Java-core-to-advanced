package com.example;
class Parent{
	int a=20;
	static int b=10;
	int c;
	Parent(){
		System.out.println("This is Parent constructor");
	}
	static 
	{
		System.out.println("This is parent static block");
		
	}
	{
		System.out.println("This is parent non-static block");
	}
	void add() {
		c=a+b;
		System.out.println("Addition is:"+c);
	}
}

class Child extends Parent{
	Child(){
		System.out.println("This is Child constructor");
		
	}
	static {
		System.out.println("This is child static block");
		
	}
	{
		System.out.println("This is child non-static block");
	}
	static void sub() {
		Child c1=new Child();
		c1.c=c1.a-b;
		System.out.println("Subtraction is:"+c1.c);
		
	}
}
class GrandChild extends Child{
	GrandChild(){
		System.out.println("This is GrandChild constructor");
		
	}
	static {
		System.out.println("This is Grandchild static block");
		
	}
	{
		System.out.println("This is Grandchild non-static block");
	}
	void multi() {
		c=a*b;
		System.out.println("Multiplication is:"+c);
		
	}
}
class GreatGrandChild extends GrandChild{
	GreatGrandChild(){
		System.out.println("This is GreatGrandChild constructor");
		
	}
	static {
		System.out.println("This is GreatGrandchild static block");
		
	}
	{
		System.out.println("This is GreatGrandchild non-static block");
	}
	static void div() {
		GreatGrandChild g1=new GreatGrandChild();
		g1.c=g1.a/b;
		System.out.println("Division is:"+g1.c);
		
	}
}


public class Test {

	public static void main(String[] args) {
		GreatGrandChild g2=new GreatGrandChild();
		g2.add();
		GreatGrandChild.sub();
		g2.multi();
		GreatGrandChild.div();
		

	}

}
