package com.array1;
import java.util.Scanner;
public class Multidimen {

	public static void main(String[] args) {
		int a[][]=new int[3][3];
		Scanner scr=new Scanner(System.in);
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				a[i][j]=scr.nextInt();
			}
			
		}
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(" "+a[i][j]);
			}
			System.out.println();
		}

	}

}
