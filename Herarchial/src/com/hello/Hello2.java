package com.hello;
class Parent{
	Parent(){
		System.out.println("This is parent constructor");
	}
}
class Child1 extends Parent{
	Child1(){
		System.out.println("This is Child1 constructor");
	}
}
class Child2 extends Parent{
	Child2(){
		System.out.println("This is Child2 constructor");
	}
}
public class Hello2 {

	public static void main(String[] args) {
		Child1 c1=new Child1();
		Child2 c2=new Child2();
	

	}

}
