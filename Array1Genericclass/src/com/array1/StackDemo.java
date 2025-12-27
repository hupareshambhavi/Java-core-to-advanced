package com.array1;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<String> s1=new Stack();
		s1.push("hello");
		s1.push("Ram");
		s1.push("New");
		s1.push("Shyam");
		System.out.println(s1);
		s1.pop();
		System.out.println(s1);
		System.out.println(s1.peek());//gives the top element
		

	}

}
