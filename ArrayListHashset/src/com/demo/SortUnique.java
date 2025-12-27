package com.demo;
import java.util.*;
public class SortUnique {
	public static void main(String [] args) {
		ArrayList<Integer> list=new ArrayList<Integer>(5);
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter the size");
		int size=scr.nextInt();
		for(int i=0;i<size;i++) {
			list.add(scr.nextInt());
		}
		HashSet<Integer> hash=new HashSet<>(list);
		System.out.println(hash);
		
	}

}
