package com.example;

import java.util.ArrayList;

public class Test {

	public static void main(String[] args) {
		ArrayList<ArrayDemo> a1=new ArrayList<ArrayDemo>();
		ArrayDemo a2=new ArrayDemo(2,"Ram","Pune");
		a1.add(a2);
		a1.add(new ArrayDemo(2,"Ajay","hyd"));
		System.out.println(a1);
	}

}
