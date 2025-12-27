package com.interface2;
interface I1{
	public void demo();
}
interface I2{
	public void demo();
}
public class Interface2 implements I1,I2 {
	public void demo() {
		System.out.println("This is implementation");
	}
	public static void main(String [] args) {
		I1 i1=new Interface2();
		i1.demo();
		I2 i2=new Interface2();
		i2.demo();
	
	}

}
