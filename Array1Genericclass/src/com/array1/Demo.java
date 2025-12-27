package com.array1;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		int arr[]=new int[5];
		Scanner scr=new Scanner(System.in);
		for(int i=0;i<arr.length;i++) {
			arr[i]=scr.nextInt();
			
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
			
		}
		
		
		
		
	}

}
