package com.hello;

import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class NavigableSetDemo {

	public static void main(String[] args) {
		//NavigableSet n1=new TreeSet();
		//Set n1=new TreeSet();
		SortedSet n1=new TreeSet();
		n1.add(102);
		n1.add(103);
		n1.add(101);
		n1.add(104);
		n1.add(105);
		n1.add(101);
		System.out.println(n1);
		//System.out.println(n1.descendingSet());
		//System.out.println(n1);
		
		

	}

}
