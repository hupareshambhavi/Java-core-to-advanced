package com.example;

public class NameThread {


	public static void main(String[] args) {
		Thread t1=new Thread();
		System.out.println(t1.getName());
		t1.setName("ThreadNewName");
		System.out.println(t1.getName());
		Thread t2=new Thread();
		System.out.println(t2.getName());
		
	}

}
