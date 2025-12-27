package com.example;



public class Abc {
	int id;
	static String name;
	String city;
	static int salary;
	String dept;
	static void getdata(int id,String name,String city) {
		Abc a1=new Abc();
		a1.id=id;
		a1.city=city;
		System.out.println("Id is:"+a1.id);
		System.out.println("Name is:"+name);
		System.out.println("City is:"+a1.city);
		
	}

	public static void main(String[] args) {
		Abc.getdata(200, "Ram","pune");
		// TODO Auto-generated method stub

	}

}
