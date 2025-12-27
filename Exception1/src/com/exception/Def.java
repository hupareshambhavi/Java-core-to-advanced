package com.exception;

public class Def {

	public static void main(String[] args) {
		int a[]= {1,2,3,4};
		try {
			System.out.println(a[9]);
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


