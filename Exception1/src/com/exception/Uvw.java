package com.exception;

public class Uvw {

	public static void main(String[] args) {
		try {
			Object x=new Integer(0);
			System.out.println((String)x);
			
		}
		catch(ClassCastException c) {
			System.out.println("class cast Exception");
			
		}

	}

}
