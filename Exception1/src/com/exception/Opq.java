package com.exception;

public class Opq {

	public static void main(String[] args) {
		int a=10;
		int b=0;
		int c;
		int x[]= {1,2,3,4,5};
		try {
			c=a/b;
		}
		catch(ArithmeticException ae) {
			System.out.println("Division by zero error");
			try {
				System.out.println(x[5]);
			}
			catch(ArrayIndexOutOfBoundsException d) 
			{
				System.out.println("Array Out of Bound");
			}
			catch(Exception e) {
				System.out.println("All exceptions ");
				
			}
		}
	}

}
