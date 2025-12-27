package com.exception;

public class Xyz {
	public static void main(String[] args) {
		int a=10;
		int b=0;
		int c;
		int x[]= {1,2,3,4,5};
		try {
			c=a/b;
			//System.out.println("Hello");
			try {
				System.out.println(x[9]);
			}
			catch(ArrayIndexOutOfBoundsException d) {
				System.out.println("Array out of bounds");
				
			}
			catch(ArithmeticException ae) {
				System.out.println("Division by zero error");
			}
			catch(Exception e) {
				System.out.println("All exception");
			}
			finally {
				System.out.println("inner finally");
				
			}
			
		}
		catch(ArrayIndexOutOfBoundsException d) {
			System.out.println("Array out of bounds");
			
		}
		catch(ArithmeticException ae) {
			System.out.println("Division by zero error");
		}
		catch(Exception e) {
			System.out.println("All exception");
		}
		finally {
			System.out.println("outer finally");
			
		}
	}

}
