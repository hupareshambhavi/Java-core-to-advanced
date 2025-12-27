package com.hello;

//import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		TreeSet s1=new TreeSet();//Sorts the set 
		s1.add(12);
		s1.add(33);
		s1.add(6);
		s1.add(89);
		s1.add(123);
		System.out.println(s1);
		s1.pollLast();//deletes largest element
		System.out.println(s1);
		s1.pollFirst();
		System.out.println(s1);//deletes smallest element
		
		

	}

}
