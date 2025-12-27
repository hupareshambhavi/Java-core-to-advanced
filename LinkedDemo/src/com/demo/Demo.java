package com.demo;

import java.util.LinkedList;

public class Demo {

	public static void main(String[] args) {
		LinkedList<Integer> l1=new LinkedList<Integer>();
		l1.add(5);
		l1.add(2);
		l1.add(6);
		l1.add(8);
		System.out.println(l1);
		l1.addFirst(11);
		System.out.println(l1);
		l1.addLast(13);
		System.out.println(l1);
		l1.remove();
		System.out.println(l1);
		

	}

}
