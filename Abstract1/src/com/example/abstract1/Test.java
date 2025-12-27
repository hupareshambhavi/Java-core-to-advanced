package com.example.abstract1;

public class Test extends Hello {
	public void demo() {
		System.out.println("Demo method");
	}

	public static void main(String[] args) {
		Hello h1=new Test();
		h1.demo();
		h1.display();
		
		

	}

}
