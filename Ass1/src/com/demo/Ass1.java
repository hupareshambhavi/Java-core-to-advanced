package com.demo;

public class Ass1 {
	int id;
	String name;
	static String city;
	static double salary;
	String department;
	Ass1(){
		System.out.println("This is default constructor");
		
	}
	Ass1(int id,String name){
		this.id=id;
		this.name=name;
		
	}
	static void show(String city,double salary) {
		Ass1.city=city;
		Ass1.salary=salary;
		
		
	}
	void abc(String department) {
		this.department=department;
	}
	void display() {
		System.out.println("Id is:"+id);
		System.out.println("Name is:"+name);
		System.out.println("City is:"+city);
		System.out.println("Salary is:"+salary);
		System.out.println("department is:"+department);
	}

	public static void main(String[] args) {
		Ass1 a1=new Ass1(8,"Ram");
		//a2=new Ass1(8,"Ram");
		Ass1.show("pune",2000);
		a1.abc("HR");
		a1.display();
		

	}

}
