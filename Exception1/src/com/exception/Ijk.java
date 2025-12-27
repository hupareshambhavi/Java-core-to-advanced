package com.exception;

public class Ijk {

	public static void main(String[] args) {
		int a=10;
		int b=0;
		int c;
		int x[]={1,2,3,4};
		try {
			c=a/b;
		}
		catch(ArithmeticException ae) {
			System.out.println("Division by zero");
			
		}
		catch(ArrayIndexOutOfBoundsException d) {
			System.out.println("Array out of bounds");
			
			
		}
		catch(Exception e) {
			System.out.println("Handles all kind of exceptions");		}

		
	
		try {
			System.out.println(x[9]);
	
		}
		catch(ArithmeticException ae) {
			System.out.println("Division by zero");
			
		}
		catch(ArrayIndexOutOfBoundsException d) {
			System.out.println("Array out of bounds");
			
		}
		catch(Exception e) {
			System.out.println("Handles all kind of exceptions");
		}
		finally {
			System.out.println("finally");
			
		}
}

}
