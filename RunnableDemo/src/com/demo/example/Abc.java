package com.demo.example;

public class Abc implements Runnable{

	@Override
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Value of i is:"+i);
		}
		
	}
	

}
