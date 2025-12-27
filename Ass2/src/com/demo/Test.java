package com.demo;


class Parent{
	int id;
	static String name;
	String city;
	static int salary;
	String dept;
	static void getdisplay(int id,String name,String city) {
	    Parent a1=new Parent();
		a1.id=id;
		a1.city=city;
		System.out.println("Id is:"+a1.id);
		System.out.println("Name is:"+name);
		System.out.println("City is:"+a1.city);
	}
}
class Child extends Parent{
	void getdemo(int salary,String dept) {
		this.dept=dept;
		System.out.println("Salary is:"+salary);
		System.out.println("Deaprtment is:"+dept);
		
		
	}
}
public class Test {

	public static void main(String[] args) {
		Child c1=new Child();
		Child.getdisplay(2,"Ram","Pune");
		c1.getdemo(20,"IT");


	}

}
