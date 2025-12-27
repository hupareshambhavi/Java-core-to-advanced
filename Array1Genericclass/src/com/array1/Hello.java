package com.array1;

import java.util.ArrayList;
import java.util.Iterator;

public class Hello {

	public static void main(String[] args) {
		ArrayList<String> aList=new ArrayList<String>();
		aList.add("hyd");
		aList.add("Ram");
		aList.add("bye");
		aList.add("Hello");
		aList.add("next");
		Iterator i1=aList.iterator();
		while(i1.hasNext()) {
			System.out.println(i1.next());
		}
		

	}

}
