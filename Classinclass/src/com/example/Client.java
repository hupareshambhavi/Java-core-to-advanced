package com.example;
 class Demo{
	public void display() {
		System.out.println("This is outer class");
	}
	public class Demo1{
		public void display1() {
			System.out.println("This is inner class method");
		}
		
	}
}
public class Client {

	public static void main(String[] args) {
		Demo d1=new Demo();
		d1.display();
		Demo.Demo1 d2=d1.new Demo1();
		d2.display1();

		

	}

}
