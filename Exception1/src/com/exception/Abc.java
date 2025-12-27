package com.exception;

public class Abc {

	public static void main(String[] args) {
		int a=10;
		int b=0;
		int c;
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
			System.out.println("Handles all kind of exceptions");	
			}
		finally {
			System.out.println("finally");
		}

		}
		

}
