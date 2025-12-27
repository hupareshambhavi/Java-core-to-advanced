package com.demo;
interface Parent1{
	public void demo();
	
}
interface Parent2{
	public void Demo();
}
class Child implements Parent1,Parent2{
	public void demo() {
		System.out.println("This is Parent1 class");
	}
	public void Demo() {
		System.out.println("This is Parent2 class");
	}
	
	
	
}


public class Hello1 {
	
	public static void main(String[] args) {
		/*Child c1=new Child();
		c1.demo();
		c1.demo();*/
		Parent1 p1=new Child();
		Parent2 p2=new Child();
		p1.demo();
		p2.Demo();
		
		
	}

}
