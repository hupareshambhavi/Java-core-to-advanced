package com.example;

public class IRClass extends InheritanceRun  {
	public void run() {
		System.out.println("This is child run method");
	}

	public static void main(String[] args) {
		IRClass i1= new IRClass();
		i1.start();
		//Even IRClass extends InheritanceRun still and not 
		//thread still it will call child class run as object is created of IRClass

	}

}
