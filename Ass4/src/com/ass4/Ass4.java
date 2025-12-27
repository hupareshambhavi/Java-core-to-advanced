package com.ass4;
interface I1{
	public void demo();
	public void demo1();
}
interface I2{
	public void demo2();
	public void demo3();
}
interface I3 extends I1,I2{
	public void demo4();
}
public class Ass4 implements I3 {
	public void demo() {
		System.out.println("This is demo method");
	}
	public void demo1() {
		System.out.println("This is demo1 method");
	}
	public void demo2() {
		System.out.println("This is demo2 method");
	}
	public void demo3() {
		System.out.println("This is demo3 method");
	}
	public void demo4() {
		System.out.println("This is demo4 method");
	}

	public static void main(String[] args) {
		/*Ass4 a1=new Ass4();
		a1.demo();
		a1.demo1();
		a1.demo2();
		a1.demo3();
		a1.demo4();*/
		I3 b1=new Ass4();
		b1.demo();
		b1.demo1();
		b1.demo2();
		b1.demo3();
		b1.demo4();
		
		
	}

}
