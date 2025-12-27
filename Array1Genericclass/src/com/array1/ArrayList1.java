package com.array1;
//import java.util.List;
import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {
		ArrayList aList=new ArrayList();
		aList.add("hyd");
		aList.add(101.5);
		aList.add(500);
		aList.add("Hello");
		aList.add('q');
		/*System.out.println(aList);
		System.out.println(aList.contains("hyd"));
		System.out.println(aList.remove("hyd"));
		System.out.println(aList);*/
		ArrayList aList1=new ArrayList();
		aList1=aList;
		System.out.println(aList);
		System.out.println(aList.equals(aList1));
		
		

	}

}
