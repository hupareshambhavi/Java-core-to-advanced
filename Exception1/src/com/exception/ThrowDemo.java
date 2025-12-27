package com.exception;

public class ThrowDemo {

	public static void main(String[] args) {
		try {
			System.out.println("Try block");
			throw new ArrayIndexOutOfBoundsException();
		}
		/*catch(ArrayIndexOutOfBoundsException ae) {
			System.out.println("Array out of bound");
			
		}*/
		catch(Exception e) {
			System.out.println("All exceptions");
		}

	}

}
