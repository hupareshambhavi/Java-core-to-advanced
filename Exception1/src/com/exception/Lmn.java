package com.exception;

public class Lmn {

	public static void main(String[] args) {
		int a=10;
		int b=0;
		int c;
		int x[]= {1,2,3,4,5};
		try {
			//c=a/b;
			System.out.println("Hello");
			try {
				System.out.println(x[9]);
			}
			catch(ArrayIndexOutOfBoundsException ai) {
				System.out.println("Array index out of bound");
			}
			catch(ArithmeticException ae) {
				System.out.println("Division by Zero");
				
			}
			catch(Exception e) {
				System.out.println("Exception all");
				
			}
		}
		catch(ArrayIndexOutOfBoundsException ai) {
			System.out.println("Array index out of bound");
		}
		catch(ArithmeticException ae) {
			System.out.println("Division by Zero");
			
		}
		catch(Exception e) {
			System.out.println("Exception all");
			
		}
	}

}
