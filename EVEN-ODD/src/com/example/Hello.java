package com.example;

import java.util.Scanner;

public class Hello {
	void display() {
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter any number:");
		int n=scr.nextInt();
		if(n%2==0) {
			System.out.println("Even");
		}
		else {
			System.out.println("Odd");
		}
	}

	public static void main(String[] args) {
		Hello h1=new Hello();
		h1.display();
		// TODO Auto-generated method stub

	}

}
