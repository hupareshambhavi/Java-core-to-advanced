package com.hello;

import java.util.HashSet;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

public class HashSetDemo {

	public static void main(String[] args) {
		Set s1=new HashSet();
		s1.add(101);
		s1.add(102);
		s1.add(103);
		s1.add(104);
		s1.add(101);//this will not print as set does not 
		s1.add("hello"); //allow duplicate elements 
		System.out.println(s1);

	}

}
